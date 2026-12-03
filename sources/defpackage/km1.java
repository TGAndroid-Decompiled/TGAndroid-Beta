package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
public final class km1 implements Runnable {
    public final byte a;
    public final cw1 b;
    public final boolean c;

    public km1(cw1 cw1Var, int i) {
        this.a = (byte) 4;
        this.b = cw1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        String str;
        int i2;
        int i3;
        md2 md2Var;
        u87 messageObject;
        byte b = this.a;
        boolean z = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.e = cw1Var.getMessagesController().M0(Long.valueOf(cw1Var.e.id));
                if (cw1Var.Y7()) {
                    TLRPC.Chat chat = cw1Var.e;
                    if (chat.in_news || !oe2.r0(chat)) {
                        cw1Var.ub = false;
                        if (z && !cw1Var.e.in_news) {
                            cw1Var.P4(true, false, true);
                            return;
                        }
                        if (cw1Var.e.in_news) {
                            i = 2131752488;
                        } else {
                            i = 2131752490;
                        }
                        cw1Var.Yb(i);
                    }
                }
                cw1Var.Oc(false);
                return;
            case 1:
                if (z) {
                    str = "upload_speed";
                } else {
                    str = "download_speed";
                }
                cw1Var.presentFragment(new PremiumPreviewFragment(0, str));
                return;
            case 2:
                cw1Var.getNotificationsController().G(cw1Var.l6, 0L, !z ? 1 : 0);
                cw1Var.Oc(false);
                if (z) {
                    i2 = 2131752302;
                } else {
                    i2 = 2131752380;
                }
                cw1Var.Yb(i2);
                return;
            case 3:
                cw1Var.getMessagesController().b(!z ? 1 : 0, 0, cw1Var.l6);
                if (z) {
                    i3 = 2131752232;
                } else {
                    i3 = 2131752425;
                }
                cw1Var.Yb(i3);
                return;
            case 4:
                xr1 xr1Var = cw1Var.A0;
                if (xr1Var != null) {
                    int childCount = xr1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = cw1Var.A0.getChildAt(i4);
                        if ((childAt instanceof md2) && (messageObject = (md2Var = (md2) childAt).getMessageObject()) != null && messageObject.T(cw1Var.V3)) {
                            md2Var.K3(z ? 1 : 0, true, true);
                        }
                    }
                }
                cw1Var.V3 = null;
                return;
            default:
                cw1Var.gd(0, z);
                return;
        }
    }

    public km1(cw1 cw1Var, boolean z, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = z;
    }
}
