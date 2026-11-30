package defpackage;

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class ly implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;

    public ly(Object obj, long j, byte b) {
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
                ty tyVar = (ty) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!jfc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == wec.h(tyVar.a).e()) {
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
                Runnable runnable = tyVar.i2;
                if (runnable != null) {
                    runnable.run();
                }
                tyVar.dismiss();
                return;
            case 1:
                gk3 gk3Var = (gk3) obj;
                ef7 messagesController = gk3Var.getMessagesController();
                long j2 = this.b;
                boolean p2 = messagesController.p2(j2, 0L, null);
                if (!p2) {
                    gk3Var.getNotificationsController().T(j2, 3, 0L);
                } else {
                    gk3Var.getNotificationsController().T(j2, 4, 0L);
                }
                e31.A(gk3Var, !p2, null).j();
                gk3Var.finishPreviewFragment();
                return;
            case 2:
                qz4 qz4Var = (qz4) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    qz4Var.dismiss();
                    S2.presentFragment(ProfileActivity.P2(j));
                    return;
                }
                return;
            case 3:
                ny5 ny5Var = (ny5) obj;
                ny5Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = ny5Var.m1;
                ConnectionsManager.getInstance(ny5Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new ax4(ny5Var, this.b, tL_messages_importChatInvite, (byte) 1), 2);
                return;
            case 4:
                t98 t98Var = (t98) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                t98Var.z0.L(new ProfileActivity(bundle2, null));
                return;
            default:
                ((e99) obj).f.a(Long.valueOf(j));
                return;
        }
    }
}
