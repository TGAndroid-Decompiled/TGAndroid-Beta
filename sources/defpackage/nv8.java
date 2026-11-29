package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class nv8 implements flc {
    public final ys8 a;

    public nv8(ys8 ys8Var) {
        this.a = ys8Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        ys8 ys8Var = this.a;
        int i2 = ys8Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            ys8Var.p1 = i;
        }
        he7 he7Var = ys8Var.T0;
        if (he7Var != null) {
            sv8 sv8Var = ys8Var.E0;
            if (sv8Var != null) {
                i3 = sv8Var.j();
            }
            he7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        ep5 ep5Var;
        ys8 ys8Var = this.a;
        ys8Var.B(f, i);
        if (i2 == 0) {
            int k = ys8Var.E0.k(i);
            ys8Var.getCurrentItemView();
            int childCount = ys8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ys8Var.getChildAt(i3);
                if (childAt instanceof df0) {
                    sv8 sv8Var = ys8Var.E0;
                    int k2 = sv8Var.k(sv8Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((df0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < ys8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            ep5 ep5Var2 = (ep5) ys8Var.X0.get(k2);
                            if (ep5Var2 != null) {
                                ad4 G = ad4.G(ys8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = ep5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    ad4.K.c(new lx3(G, tL_fileLocationToBeDeprecated, (byte) 19));
                                }
                            }
                        } else if (z) {
                            ln m = imageReceiver.m();
                            if (m != null && (ep5Var = (ep5) ys8Var.X0.get(k2)) != null) {
                                m.y(ep5Var.j, false, true);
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
