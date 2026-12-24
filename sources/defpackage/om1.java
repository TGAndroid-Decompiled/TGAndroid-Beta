package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class om1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final boolean c;

    public om1(zv1 zv1Var, int i) {
        this.a = (byte) 3;
        this.b = zv1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        yd2 yd2Var;
        fc7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.e = zv1Var.getMessagesController().M0(Long.valueOf(zv1Var.e.id));
                if (zv1Var.W7()) {
                    TLRPC.Chat chat = zv1Var.e;
                    if (chat.in_news || !bf2.r0(chat)) {
                        zv1Var.zb = false;
                        if (z && !zv1Var.e.in_news) {
                            zv1Var.O4(true, false, true);
                            return;
                        }
                        if (zv1Var.e.in_news) {
                            i = 2131752490;
                        } else {
                            i = 2131752492;
                        }
                        zv1Var.ac(i);
                        if (z && zv1Var.e.in_news) {
                            an1 an1Var = zv1Var.Eb;
                            if (zv1Var.W7() && !zv1Var.isFinishing()) {
                                zv1Var.Ab = true;
                                bm.r(an1Var);
                                bm.h3(an1Var, 3000L);
                            }
                        }
                    }
                }
                zv1Var.Sc(zv1Var.Ab);
                return;
            case 1:
                zv1Var.getNotificationsController().G(zv1Var.m6, 0L, !z ? 1 : 0);
                zv1Var.Sc(false);
                if (z) {
                    i2 = 2131752301;
                } else {
                    i2 = 2131752379;
                }
                zv1Var.ac(i2);
                return;
            case 2:
                zv1Var.getMessagesController().b(!z ? 1 : 0, 0, zv1Var.m6);
                if (z) {
                    i3 = 2131752231;
                } else {
                    i3 = 2131752427;
                }
                zv1Var.ac(i3);
                return;
            case 3:
                yr1 yr1Var = zv1Var.B0;
                if (yr1Var != null) {
                    int childCount = yr1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = zv1Var.B0.getChildAt(i4);
                        if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject.U(zv1Var.W3)) {
                            yd2Var.Y3(z ? 1 : 0, true, true);
                        }
                    }
                }
                zv1Var.W3 = null;
                return;
            default:
                zv1Var.ld(0, z);
                return;
        }
    }

    public om1(zv1 zv1Var, boolean z, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = z;
    }
}
