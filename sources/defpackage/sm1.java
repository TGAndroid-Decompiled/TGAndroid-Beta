package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;
public final class sm1 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final boolean c;

    public sm1(gw1 gw1Var, int i) {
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
        yd2 yd2Var;
        db7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.e = gw1Var.getMessagesController().M0(Long.valueOf(gw1Var.e.id));
                if (gw1Var.V7()) {
                    TLRPC.Chat chat = gw1Var.e;
                    if (chat.in_news || !bf2.r0(chat)) {
                        gw1Var.xb = false;
                        if (z && !gw1Var.e.in_news) {
                            gw1Var.O4(true, false, true);
                            return;
                        }
                        if (gw1Var.e.in_news) {
                            i = 2131752490;
                        } else {
                            i = 2131752492;
                        }
                        gw1Var.Xb(i);
                        if (z && gw1Var.e.in_news) {
                            on1 on1Var = gw1Var.Cb;
                            if (gw1Var.V7() && !gw1Var.isFinishing()) {
                                gw1Var.yb = true;
                                bm.r(on1Var);
                                bm.g3(on1Var, 3000L);
                            }
                        }
                    }
                }
                gw1Var.Oc(gw1Var.yb);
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
                gw1Var.Oc(false);
                if (z) {
                    i2 = 2131752304;
                } else {
                    i2 = 2131752382;
                }
                gw1Var.Xb(i2);
                return;
            case 3:
                gw1Var.getMessagesController().b(!z ? 1 : 0, 0, gw1Var.l6);
                if (z) {
                    i3 = 2131752234;
                } else {
                    i3 = 2131752427;
                }
                gw1Var.Xb(i3);
                return;
            case 4:
                es1 es1Var = gw1Var.A0;
                if (es1Var != null) {
                    int childCount = es1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = gw1Var.A0.getChildAt(i4);
                        if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject.T(gw1Var.V3)) {
                            yd2Var.O3(z ? 1 : 0, true, true);
                        }
                    }
                }
                gw1Var.V3 = null;
                return;
            default:
                gw1Var.hd(0, z);
                return;
        }
    }

    public sm1(gw1 gw1Var, boolean z, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = z;
    }
}
