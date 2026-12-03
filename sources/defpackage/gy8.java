package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class gy8 implements doc {
    public final ny8 a;

    public gy8(ny8 ny8Var) {
        this.a = ny8Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        ny8 ny8Var = this.a;
        int i2 = ny8Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            ny8Var.p1 = i;
        }
        hg7 hg7Var = ny8Var.T0;
        if (hg7Var != null) {
            my8 my8Var = ny8Var.E0;
            if (my8Var != null) {
                i3 = my8Var.j();
            }
            hg7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        cr5 cr5Var;
        ny8 ny8Var = this.a;
        ny8Var.B(f, i);
        if (i2 == 0) {
            int k = ny8Var.E0.k(i);
            if (ny8Var.j1) {
                k--;
            }
            ny8Var.getCurrentItemView();
            int childCount = ny8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ny8Var.getChildAt(i3);
                if (childAt instanceof af0) {
                    my8 my8Var = ny8Var.E0;
                    int k2 = my8Var.k(my8Var.d.indexOf(childAt));
                    if (ny8Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((af0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < ny8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            cr5 cr5Var2 = (cr5) ny8Var.X0.get(k2);
                            if (cr5Var2 != null) {
                                pe4 H = pe4.H(ny8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = cr5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    pe4.K.c(new c24(H, tL_fileLocationToBeDeprecated, (byte) 17));
                                }
                            }
                        } else if (z) {
                            sm m = imageReceiver.m();
                            if (m != null && (cr5Var = (cr5) ny8Var.X0.get(k2)) != null) {
                                m.y(cr5Var.j, false, true);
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
