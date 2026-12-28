package defpackage;

import android.view.View;
public final class um1 implements Runnable {
    public final byte a;
    public final yv1 b;
    public final boolean c;

    public um1(yv1 yv1Var, int i) {
        this.a = (byte) 3;
        this.b = yv1Var;
        this.c = i;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        int i3;
        od2 od2Var;
        xa7 messageObject;
        byte b = this.a;
        boolean z = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.e = yv1Var.getMessagesController().O0(Long.valueOf(yv1Var.e.id));
                if (yv1Var.h8()) {
                    tub tubVar = yv1Var.e;
                    if (tubVar.in_news || !pe2.r0(tubVar)) {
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
                        yv1Var.nc(i);
                        if (z && yv1Var.e.in_news) {
                            gn1 gn1Var = yv1Var.Jb;
                            if (yv1Var.h8() && !yv1Var.isFinishing()) {
                                yv1Var.Fb = true;
                                nm.r(gn1Var);
                                nm.i3(gn1Var, 3000L);
                            }
                        }
                    }
                }
                yv1Var.fd(yv1Var.Fb);
                return;
            case 1:
                yv1Var.getNotificationsController().G(yv1Var.q6, 0L, !z ? 1 : 0);
                yv1Var.fd(false);
                if (z) {
                    i2 = 2131752269;
                } else {
                    i2 = 2131752347;
                }
                yv1Var.nc(i2);
                return;
            case 2:
                yv1Var.getMessagesController().b(!z ? 1 : 0, 0, yv1Var.q6);
                if (z) {
                    i3 = 2131752199;
                } else {
                    i3 = 2131752395;
                }
                yv1Var.nc(i3);
                return;
            case 3:
                cs1 cs1Var = yv1Var.E0;
                if (cs1Var != null) {
                    int childCount = cs1Var.getChildCount();
                    for (int i4 = 0; i4 < childCount; i4++) {
                        View childAt = yv1Var.E0.getChildAt(i4);
                        if ((childAt instanceof od2) && (messageObject = (od2Var = (od2) childAt).getMessageObject()) != null && messageObject.U(yv1Var.Z3)) {
                            od2Var.a4(z ? 1 : 0, true, true);
                        }
                    }
                }
                yv1Var.Z3 = null;
                return;
            default:
                yv1Var.zd(0, z);
                return;
        }
    }

    public um1(yv1 yv1Var, boolean z, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = z;
    }
}
