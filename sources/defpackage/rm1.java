package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
public final class rm1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final boolean c;

    public rm1(gw1 gw1Var, int i) {
        this.a = (byte) 4;
        this.b = gw1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        String str;
        int i2;
        int i3;
        qd2 qd2Var;
        k97 messageObject;
        byte b = this.a;
        boolean z = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.e = gw1Var.getMessagesController().M0(Long.valueOf(gw1Var.e.id));
                if (gw1Var.Y7()) {
                    TLRPC.Chat chat = gw1Var.e;
                    if (chat.in_news || !se2.r0(chat)) {
                        gw1Var.ub = false;
                        if (z && !gw1Var.e.in_news) {
                            gw1Var.P4(true, false, true);
                            return;
                        }
                        if (gw1Var.e.in_news) {
                            i = 2131752489;
                        } else {
                            i = 2131752491;
                        }
                        gw1Var.Zb(i);
                        if (z && gw1Var.e.in_news) {
                            nn1 nn1Var = gw1Var.zb;
                            if (gw1Var.Y7() && !gw1Var.isFinishing()) {
                                gw1Var.vb = true;
                                ul.r(nn1Var);
                                ul.f3(nn1Var, 3000L);
                            }
                        }
                    }
                }
                gw1Var.Qc(gw1Var.vb);
                return;
            case 1:
                if (z) {
                    str = "upload_speed";
                } else {
                    str = "download_speed";
                }
                gw1Var.presentFragment(new PremiumPreviewFragment(0, str));
                return;
            case 2:
                gw1Var.getNotificationsController().G(gw1Var.l6, 0L, !z ? 1 : 0);
                gw1Var.Qc(false);
                if (z) {
                    i2 = 2131752303;
                } else {
                    i2 = 2131752381;
                }
                gw1Var.Zb(i2);
                return;
            case 3:
                gw1Var.getMessagesController().b(!z ? 1 : 0, 0, gw1Var.l6);
                if (z) {
                    i3 = 2131752233;
                } else {
                    i3 = 2131752426;
                }
                gw1Var.Zb(i3);
                return;
            case 4:
                cs1 cs1Var = gw1Var.A0;
                if (cs1Var != null) {
                    int childCount = cs1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = gw1Var.A0.getChildAt(i4);
                        if ((childAt instanceof qd2) && (messageObject = (qd2Var = (qd2) childAt).getMessageObject()) != null && messageObject.T(gw1Var.V3)) {
                            qd2Var.H3(z ? 1 : 0, true, true);
                        }
                    }
                }
                gw1Var.V3 = null;
                return;
            default:
                gw1Var.id(0, z);
                return;
        }
    }

    public rm1(gw1 gw1Var, boolean z, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = z;
    }
}
