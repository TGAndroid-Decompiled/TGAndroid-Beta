package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class iy8 implements eoc {
    public final py8 a;

    public iy8(py8 py8Var) {
        this.a = py8Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        py8 py8Var = this.a;
        int i2 = py8Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            py8Var.p1 = i;
        }
        jg7 jg7Var = py8Var.T0;
        if (jg7Var != null) {
            oy8 oy8Var = py8Var.E0;
            if (oy8Var != null) {
                i3 = oy8Var.j();
            }
            jg7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        er5 er5Var;
        py8 py8Var = this.a;
        py8Var.B(f, i);
        if (i2 == 0) {
            int k = py8Var.E0.k(i);
            if (py8Var.j1) {
                k--;
            }
            py8Var.getCurrentItemView();
            int childCount = py8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = py8Var.getChildAt(i3);
                if (childAt instanceof bf0) {
                    oy8 oy8Var = py8Var.E0;
                    int k2 = oy8Var.k(oy8Var.d.indexOf(childAt));
                    if (py8Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((bf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < py8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            er5 er5Var2 = (er5) py8Var.X0.get(k2);
                            if (er5Var2 != null) {
                                qe4 H = qe4.H(py8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = er5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    qe4.K.b(new d24(H, tL_fileLocationToBeDeprecated, (byte) 17));
                                }
                            }
                        } else if (z) {
                            tm m = imageReceiver.m();
                            if (m != null && (er5Var = (er5) py8Var.X0.get(k2)) != null) {
                                m.y(er5Var.j, false, true);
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
