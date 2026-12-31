package defpackage;

import android.view.View;
public final class cm1 implements Runnable {
    public final byte a;
    public final wu1 b;
    public final boolean c;

    public cm1(wu1 wu1Var, int i) {
        this.a = (byte) 3;
        this.b = wu1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        hc2 hc2Var;
        z77 messageObject;
        byte b = this.a;
        boolean z = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.e = wu1Var.getMessagesController().O0(Long.valueOf(wu1Var.e.id));
                if (wu1Var.h8()) {
                    iqb iqbVar = wu1Var.e;
                    if (iqbVar.in_news || !gd2.r0(iqbVar)) {
                        wu1Var.Eb = false;
                        if (z && !wu1Var.e.in_news) {
                            wu1Var.W4(true, false, true);
                            return;
                        }
                        if (wu1Var.e.in_news) {
                            i = 2131752458;
                        } else {
                            i = 2131752460;
                        }
                        wu1Var.pc(i);
                        if (z && wu1Var.e.in_news) {
                            om1 om1Var = wu1Var.Jb;
                            if (wu1Var.h8() && !wu1Var.isFinishing()) {
                                wu1Var.Fb = true;
                                pm.r(om1Var);
                                pm.i3(om1Var, 3000L);
                            }
                        }
                    }
                }
                wu1Var.hd(wu1Var.Fb);
                return;
            case 1:
                wu1Var.getNotificationsController().J(wu1Var.q6, 0L, !z ? 1 : 0);
                wu1Var.hd(false);
                if (z) {
                    i2 = 2131752269;
                } else {
                    i2 = 2131752347;
                }
                wu1Var.pc(i2);
                return;
            case 2:
                wu1Var.getMessagesController().b(!z ? 1 : 0, 0, wu1Var.q6);
                if (z) {
                    i3 = 2131752199;
                } else {
                    i3 = 2131752395;
                }
                wu1Var.pc(i3);
                return;
            case 3:
                jr1 jr1Var = wu1Var.E0;
                if (jr1Var != null) {
                    int childCount = jr1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = wu1Var.E0.getChildAt(i4);
                        if ((childAt instanceof hc2) && (messageObject = (hc2Var = (hc2) childAt).getMessageObject()) != null && messageObject.U(wu1Var.Z3)) {
                            hc2Var.d4(z ? 1 : 0, true, true);
                        }
                    }
                }
                wu1Var.Z3 = null;
                return;
            default:
                wu1Var.Bd(0, z);
                return;
        }
    }

    public cm1(wu1 wu1Var, boolean z, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = z;
    }
}
