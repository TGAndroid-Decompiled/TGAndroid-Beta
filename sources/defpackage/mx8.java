package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class mx8 implements cnc {
    public final tx8 a;

    public mx8(tx8 tx8Var) {
        this.a = tx8Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        tx8 tx8Var = this.a;
        int i2 = tx8Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            tx8Var.p1 = i;
        }
        of7 of7Var = tx8Var.T0;
        if (of7Var != null) {
            sx8 sx8Var = tx8Var.E0;
            if (sx8Var != null) {
                i3 = sx8Var.j();
            }
            of7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        iq5 iq5Var;
        tx8 tx8Var = this.a;
        tx8Var.B(f, i);
        if (i2 == 0) {
            int k = tx8Var.E0.k(i);
            if (tx8Var.j1) {
                k--;
            }
            tx8Var.getCurrentItemView();
            int childCount = tx8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = tx8Var.getChildAt(i3);
                if (childAt instanceof ne0) {
                    sx8 sx8Var = tx8Var.E0;
                    int k2 = sx8Var.k(sx8Var.d.indexOf(childAt));
                    if (tx8Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((ne0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < tx8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            iq5 iq5Var2 = (iq5) tx8Var.X0.get(k2);
                            if (iq5Var2 != null) {
                                ud4 H = ud4.H(tx8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = iq5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    ud4.K.c(new h14(H, tL_fileLocationToBeDeprecated, (byte) 17));
                                }
                            }
                        } else if (z) {
                            km m = imageReceiver.m();
                            if (m != null && (iq5Var = (iq5) tx8Var.X0.get(k2)) != null) {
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
