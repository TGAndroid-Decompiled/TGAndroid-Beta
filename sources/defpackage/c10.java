package defpackage;

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class c10 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;

    public c10(Object obj, long j, byte b) {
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
                k10 k10Var = (k10) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!lvc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == yuc.h(k10Var.a).e()) {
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
                Runnable runnable = k10Var.h2;
                if (runnable != null) {
                    runnable.run();
                }
                k10Var.dismiss();
                return;
            case 1:
                eq3 eq3Var = (eq3) obj;
                cq7 messagesController = eq3Var.getMessagesController();
                long j2 = this.b;
                boolean t2 = messagesController.t2(j2, 0L, null);
                if (!t2) {
                    eq3Var.getNotificationsController().T(j2, 3, 0L);
                } else {
                    eq3Var.getNotificationsController().T(j2, 4, 0L);
                }
                b61.A(eq3Var, !t2, null).j();
                eq3Var.finishPreviewFragment();
                return;
            case 2:
                b95 b95Var = (b95) obj;
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    b95Var.dismiss();
                    T2.presentFragment(ProfileActivity.m3(j));
                    return;
                }
                return;
            case 3:
                i96 i96Var = (i96) obj;
                i96Var.dismiss();
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = new TLMethod_messages_importChatInvite();
                tLMethod_messages_importChatInvite.hash = i96Var.l1;
                ConnectionsManager.getInstance(i96Var.a).sendRequestTyped(tLMethod_messages_importChatInvite, null, new e55(i96Var, this.b, tLMethod_messages_importChatInvite, (byte) 1), 2);
                return;
            case 4:
                jm8 jm8Var = (jm8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                jm8Var.n0.L(new ProfileActivity(bundle2, null));
                return;
            default:
                ((jm9) obj).f.a(Long.valueOf(j));
                return;
        }
    }
}
