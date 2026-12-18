package defpackage;

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class c00 implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;

    public c00(Object obj, long j, byte b) {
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
                k00 k00Var = (k00) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!muc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == ztc.h(k00Var.a).e()) {
                                bundle.putBoolean("my_profile", true);
                            }
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putBoolean("open_gifts", true);
                        S.presentFragment(new ProfileActivity(bundle, null));
                    } else {
                        return;
                    }
                }
                Runnable runnable = k00Var.h2;
                if (runnable != null) {
                    runnable.run();
                }
                k00Var.dismiss();
                return;
            case 1:
                bp3 bp3Var = (bp3) obj;
                ep7 messagesController = bp3Var.getMessagesController();
                long j2 = this.b;
                boolean p2 = messagesController.p2(j2, 0L, null);
                if (!p2) {
                    bp3Var.getNotificationsController().T(j2, 3, 0L);
                } else {
                    bp3Var.getNotificationsController().T(j2, 4, 0L);
                }
                d51.A(bp3Var, !p2, null).j();
                bp3Var.finishPreviewFragment();
                return;
            case 2:
                u75 u75Var = (u75) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    u75Var.dismiss();
                    S2.presentFragment(ProfileActivity.i3(j));
                    return;
                }
                return;
            case 3:
                d86 d86Var = (d86) obj;
                d86Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = d86Var.l1;
                ConnectionsManager.getInstance(d86Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new c45(d86Var, this.b, tL_messages_importChatInvite, (byte) 1), 2);
                return;
            case 4:
                xl8 xl8Var = (xl8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                xl8Var.n0.L(new ProfileActivity(bundle2, null));
                return;
            default:
                ((pl9) obj).f.a(Long.valueOf(j));
                return;
        }
    }
}
