package defpackage;

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class qz implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;

    public qz(Object obj, long j, byte b) {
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
                yz yzVar = (yz) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!ijc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == uic.h(yzVar.a).e()) {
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
                Runnable runnable = yzVar.e2;
                if (runnable != null) {
                    runnable.run();
                }
                yzVar.dismiss();
                return;
            case 1:
                xl3 xl3Var = (xl3) obj;
                qh7 messagesController = xl3Var.getMessagesController();
                long j2 = this.b;
                boolean p2 = messagesController.p2(j2, 0L, null);
                if (!p2) {
                    xl3Var.getNotificationsController().T(j2, 3, 0L);
                } else {
                    xl3Var.getNotificationsController().T(j2, 4, 0L);
                }
                h41.A(xl3Var, !p2, null).j();
                xl3Var.finishPreviewFragment();
                return;
            case 2:
                w15 w15Var = (w15) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    w15Var.dismiss();
                    S2.presentFragment(ProfileActivity.a3(j));
                    return;
                }
                return;
            case 3:
                v06 v06Var = (v06) obj;
                v06Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = v06Var.i1;
                ConnectionsManager.getInstance(v06Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new gz4(v06Var, this.b, tL_messages_importChatInvite, (byte) 1), 2);
                return;
            case 4:
                dd8 dd8Var = (dd8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                dd8Var.j0.L(new ProfileActivity(bundle2, null));
                return;
            default:
                ((qc9) obj).f.a(Long.valueOf(j));
                return;
        }
    }
}
