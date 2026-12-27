package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class fo1 implements Runnable {
    public final byte a;
    public final rx1 b;
    public final boolean c;

    public fo1(rx1 rx1Var, int i) {
        this.a = (byte) 3;
        this.b = rx1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        wf2 wf2Var;
        vh7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.e = rx1Var.getMessagesController().O0(Long.valueOf(rx1Var.e.id));
                if (rx1Var.h8()) {
                    TLRPC.Chat chat = rx1Var.e;
                    if (chat.in_news || !yg2.r0(chat)) {
                        rx1Var.Eb = false;
                        if (z && !rx1Var.e.in_news) {
                            rx1Var.W4(true, false, true);
                            return;
                        }
                        if (rx1Var.e.in_news) {
                            i = 2131752458;
                        } else {
                            i = 2131752460;
                        }
                        rx1Var.nc(i);
                        if (z && rx1Var.e.in_news) {
                            ro1 ro1Var = rx1Var.Jb;
                            if (rx1Var.h8() && !rx1Var.isFinishing()) {
                                rx1Var.Fb = true;
                                an.r(ro1Var);
                                an.i3(ro1Var, 3000L);
                            }
                        }
                    }
                }
                rx1Var.fd(rx1Var.Fb);
                return;
            case 1:
                rx1Var.getNotificationsController().G(rx1Var.q6, 0L, !z ? 1 : 0);
                rx1Var.fd(false);
                if (z) {
                    i2 = 2131752269;
                } else {
                    i2 = 2131752347;
                }
                rx1Var.nc(i2);
                return;
            case 2:
                rx1Var.getMessagesController().b(!z ? 1 : 0, 0, rx1Var.q6);
                if (z) {
                    i3 = 2131752199;
                } else {
                    i3 = 2131752395;
                }
                rx1Var.nc(i3);
                return;
            case 3:
                pt1 pt1Var = rx1Var.E0;
                if (pt1Var != null) {
                    int childCount = pt1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = rx1Var.E0.getChildAt(i4);
                        if ((childAt instanceof wf2) && (messageObject = (wf2Var = (wf2) childAt).getMessageObject()) != null && messageObject.U(rx1Var.Z3)) {
                            wf2Var.a4(z ? 1 : 0, true, true);
                        }
                    }
                }
                rx1Var.Z3 = null;
                return;
            default:
                rx1Var.zd(0, z);
                return;
        }
    }

    public fo1(rx1 rx1Var, boolean z, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = z;
    }
}
