package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class qx8 implements jnc {
    public final xx8 a;

    public qx8(xx8 xx8Var) {
        this.a = xx8Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        xx8 xx8Var = this.a;
        int i2 = xx8Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            xx8Var.p1 = i;
        }
        of7 of7Var = xx8Var.T0;
        if (of7Var != null) {
            wx8 wx8Var = xx8Var.E0;
            if (wx8Var != null) {
                i3 = wx8Var.j();
            }
            of7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        iq5 iq5Var;
        xx8 xx8Var = this.a;
        xx8Var.B(f, i);
        if (i2 == 0) {
            int k = xx8Var.E0.k(i);
            if (xx8Var.j1) {
                k--;
            }
            xx8Var.getCurrentItemView();
            int childCount = xx8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = xx8Var.getChildAt(i3);
                if (childAt instanceof ne0) {
                    wx8 wx8Var = xx8Var.E0;
                    int k2 = wx8Var.k(wx8Var.d.indexOf(childAt));
                    if (xx8Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((ne0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < xx8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            iq5 iq5Var2 = (iq5) xx8Var.X0.get(k2);
                            if (iq5Var2 != null) {
                                ud4 H = ud4.H(xx8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = iq5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    ud4.K.c(new h14(H, tL_fileLocationToBeDeprecated, (byte) 17));
                                }
                            }
                        } else if (z) {
                            km m = imageReceiver.m();
                            if (m != null && (iq5Var = (iq5) xx8Var.X0.get(k2)) != null) {
                                m.y(iq5Var.j, false, true);
                            }
                            imageReceiver.u0 = false;
                            imageReceiver.x0();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void c(int i) {
    }
}
