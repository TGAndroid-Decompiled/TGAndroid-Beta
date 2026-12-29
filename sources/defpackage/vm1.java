package defpackage;

import android.view.View;
public final class vm1 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final boolean c;

    public vm1(yv1 yv1Var, int i) {
        this.a = (byte) 3;
        this.b = yv1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        pd2 pd2Var;
        dc7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.e = yv1Var.getMessagesController().O0(Long.valueOf(yv1Var.e.id));
                if (yv1Var.h8()) {
                    bxb bxbVar = yv1Var.e;
                    if (bxbVar.in_news || !qe2.r0(bxbVar)) {
                        yv1Var.Eb = false;
                        if (z && !yv1Var.e.in_news) {
                            yv1Var.W4(true, false, true);
                            return;
                        }
                        if (yv1Var.e.in_news) {
                            i = 2131752458;
                        } else {
                            i = 2131752460;
                        }
                        yv1Var.pc(i);
                        if (z && yv1Var.e.in_news) {
                            hn1 hn1Var = yv1Var.Jb;
                            if (yv1Var.h8() && !yv1Var.isFinishing()) {
                                yv1Var.Fb = true;
                                nm.r(hn1Var);
                                nm.i3(hn1Var, 3000L);
                            }
                        }
                    }
                }
                yv1Var.hd(yv1Var.Fb);
                return;
            case 1:
                yv1Var.getNotificationsController().G(yv1Var.q6, 0L, !z ? 1 : 0);
                yv1Var.hd(false);
                if (z) {
                    i2 = 2131752269;
                } else {
                    i2 = 2131752347;
                }
                yv1Var.pc(i2);
                return;
            case 2:
                yv1Var.getMessagesController().b(!z ? 1 : 0, 0, yv1Var.q6);
                if (z) {
                    i3 = 2131752199;
                } else {
                    i3 = 2131752395;
                }
                yv1Var.pc(i3);
                return;
            case 3:
                es1 es1Var = yv1Var.E0;
                if (es1Var != null) {
                    int childCount = es1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = yv1Var.E0.getChildAt(i4);
                        if ((childAt instanceof pd2) && (messageObject = (pd2Var = (pd2) childAt).getMessageObject()) != null && messageObject.U(yv1Var.Z3)) {
                            pd2Var.d4(z ? 1 : 0, true, true);
                        }
                    }
                }
                yv1Var.Z3 = null;
                return;
            default:
                yv1Var.Bd(0, z);
                return;
        }
    }

    public vm1(yv1 yv1Var, boolean z, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = z;
    }
}
