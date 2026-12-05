package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
public final class lm1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final boolean c;

    public lm1(bw1 bw1Var, int i) {
        this.a = (byte) 4;
        this.b = bw1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        String str;
        int i2;
        int i3;
        ld2 ld2Var;
        e97 messageObject;
        byte b = this.a;
        boolean z = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.e = bw1Var.getMessagesController().M0(Long.valueOf(bw1Var.e.id));
                if (bw1Var.Y7()) {
                    TLRPC.Chat chat = bw1Var.e;
                    if (chat.in_news || !ne2.r0(chat)) {
                        bw1Var.ub = false;
                        if (z && !bw1Var.e.in_news) {
                            bw1Var.P4(true, false, true);
                            return;
                        }
                        if (bw1Var.e.in_news) {
                            i = 2131752488;
                        } else {
                            i = 2131752490;
                        }
                        bw1Var.Zb(i);
                        if (z && bw1Var.e.in_news) {
                            hn1 hn1Var = bw1Var.zb;
                            if (bw1Var.Y7() && !bw1Var.isFinishing()) {
                                bw1Var.vb = true;
                                pl.r(hn1Var);
                                pl.f3(hn1Var, 3000L);
                            }
                        }
                    }
                }
                bw1Var.Pc(bw1Var.vb);
                return;
            case 1:
                if (z) {
                    str = "upload_speed";
                } else {
                    str = "download_speed";
                }
                bw1Var.presentFragment(new PremiumPreviewFragment(0, str));
                return;
            case 2:
                bw1Var.getNotificationsController().G(bw1Var.l6, 0L, !z ? 1 : 0);
                bw1Var.Pc(false);
                if (z) {
                    i2 = 2131752302;
                } else {
                    i2 = 2131752380;
                }
                bw1Var.Zb(i2);
                return;
            case 3:
                bw1Var.getMessagesController().b(!z ? 1 : 0, 0, bw1Var.l6);
                if (z) {
                    i3 = 2131752232;
                } else {
                    i3 = 2131752425;
                }
                bw1Var.Zb(i3);
                return;
            case 4:
                wr1 wr1Var = bw1Var.A0;
                if (wr1Var != null) {
                    int childCount = wr1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = bw1Var.A0.getChildAt(i4);
                        if ((childAt instanceof ld2) && (messageObject = (ld2Var = (ld2) childAt).getMessageObject()) != null && messageObject.T(bw1Var.V3)) {
                            ld2Var.K3(z ? 1 : 0, true, true);
                        }
                    }
                }
                bw1Var.V3 = null;
                return;
            default:
                bw1Var.hd(0, z);
                return;
        }
    }

    public lm1(bw1 bw1Var, boolean z, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = z;
    }
}
