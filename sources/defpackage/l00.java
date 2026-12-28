package defpackage;

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class l00 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;

    public l00(Object obj, long j, byte b) {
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
                t00 t00Var = (t00) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!n6f.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == b6f.h(t00Var.a).e()) {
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
                Runnable runnable = t00Var.h2;
                if (runnable != null) {
                    runnable.run();
                }
                t00Var.dismiss();
                return;
            case 1:
                zm3 zm3Var = (zm3) obj;
                gj7 messagesController = zm3Var.getMessagesController();
                long j2 = this.b;
                boolean t2 = messagesController.t2(j2, 0L, null);
                if (!t2) {
                    zm3Var.getNotificationsController().T(j2, 3, 0L);
                } else {
                    zm3Var.getNotificationsController().T(j2, 4, 0L);
                }
                u41.A(zm3Var, !t2, null).j();
                zm3Var.finishPreviewFragment();
                return;
            case 2:
                w45 w45Var = (w45) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    w45Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 3:
                g36 g36Var = (g36) obj;
                g36Var.dismiss();
                ?? tLMethod = new TLMethod();
                tLMethod.hash = g36Var.l1;
                ConnectionsManager.getInstance(g36Var.a).sendRequestTyped(tLMethod, null, new a15(g36Var, this.b, (Object) tLMethod, (byte) 1), 2);
                return;
            case 4:
                bf8 bf8Var = (bf8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                bf8Var.n0.L(new ProfileActivity(bundle2, null));
                return;
            default:
                ((zd9) obj).f.a(Long.valueOf(j));
                return;
        }
    }
}
