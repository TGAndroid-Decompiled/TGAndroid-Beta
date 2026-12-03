package defpackage;

import android.os.Bundle;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class lz implements View.OnClickListener {
    public final byte a;
    public final long b;
    public final Object c;

    public lz(Object obj, long j, byte b) {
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
                tz tzVar = (tz) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!mhc.C(j)) {
                        Bundle bundle = new Bundle();
                        if (j > 0) {
                            bundle.putLong("user_id", j);
                            if (j == ygc.h(tzVar.a).e()) {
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
                Runnable runnable = tzVar.e2;
                if (runnable != null) {
                    runnable.run();
                }
                tzVar.dismiss();
                return;
            case 1:
                sl3 sl3Var = (sl3) obj;
                ah7 messagesController = sl3Var.getMessagesController();
                long j2 = this.b;
                boolean p2 = messagesController.p2(j2, 0L, null);
                if (!p2) {
                    sl3Var.getNotificationsController().T(j2, 3, 0L);
                } else {
                    sl3Var.getNotificationsController().T(j2, 4, 0L);
                }
                c41.A(sl3Var, !p2, null).j();
                sl3Var.finishPreviewFragment();
                return;
            case 2:
                i15 i15Var = (i15) obj;
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    i15Var.dismiss();
                    S2.presentFragment(ProfileActivity.Q2(j));
                    return;
                }
                return;
            case 3:
                h06 h06Var = (h06) obj;
                h06Var.dismiss();
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                tL_messages_importChatInvite.hash = h06Var.i1;
                ConnectionsManager.getInstance(h06Var.a).sendRequestTyped(tL_messages_importChatInvite, null, new sy4(h06Var, this.b, tL_messages_importChatInvite, (byte) 1), 2);
                return;
            case 4:
                ob8 ob8Var = (ob8) obj;
                Bundle bundle2 = new Bundle();
                if (j >= 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                ob8Var.D0.L(new ProfileActivity(bundle2, null));
                return;
            default:
                ((ab9) obj).f.a(Long.valueOf(j));
                return;
        }
    }
}
