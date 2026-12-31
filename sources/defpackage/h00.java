package defpackage;

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class h00 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;

    public h00(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                p00 p00Var = (p00) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!iif.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == zhf.h(p00Var.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        T.presentFragment(new ProfileActivity(bundle, null));
                    } else {
                        return;
                    }
                }
                Runnable runnable = p00Var.h2;
                if (runnable != null) {
                    runnable.run();
                }
                p00Var.dismiss();
                return;
            case 1:
                jl3 jl3Var = (jl3) obj;
                gg7 messagesController = jl3Var.getMessagesController();
                long j2 = this.b;
                boolean t2 = messagesController.t2(j2, 0L, null);
                if (!t2) {
                    jl3Var.getNotificationsController().W(j2, 3, 0L);
                } else {
                    jl3Var.getNotificationsController().W(j2, 4, 0L);
                }
                j41.A(jl3Var, !t2, null).j();
                jl3Var.finishPreviewFragment();
                return;
            case 2:
                d25 d25Var = (d25) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    d25Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 3:
                wz5 wz5Var = (wz5) obj;
                wz5Var.dismiss();
                ?? tLMethod = new TLMethod();
                tLMethod.hash = wz5Var.l1;
                ConnectionsManager.getInstance(wz5Var.a).sendRequestTyped(tLMethod, null, new ly4(wz5Var, this.b, (Object) tLMethod, (byte) 1), 2);
                return;
            case 4:
                xb8 xb8Var = (xb8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                xb8Var.n0.L(new ProfileActivity(bundle2, null));
                return;
            default:
                ((ga9) obj).f.a(Long.valueOf(j));
                return;
        }
    }
}
