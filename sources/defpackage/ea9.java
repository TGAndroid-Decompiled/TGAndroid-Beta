package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ea9 implements noe {
    public final la9 a;

    public ea9(la9 la9Var) {
        this.a = la9Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        la9 la9Var = this.a;
        int i2 = la9Var.s1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            la9Var.s1 = i;
        }
        tp7 tp7Var = la9Var.W0;
        if (tp7Var != null) {
            ka9 ka9Var = la9Var.H0;
            if (ka9Var != null) {
                i3 = ka9Var.j();
            }
            tp7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        oz5 oz5Var;
        la9 la9Var = this.a;
        la9Var.B(f, i);
        if (i2 == 0) {
            int k = la9Var.H0.k(i);
            if (la9Var.m1) {
                k--;
            }
            la9Var.getCurrentItemView();
            int childCount = la9Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = la9Var.getChildAt(i3);
                if (childAt instanceof vg0) {
                    ka9 ka9Var = la9Var.H0;
                    int k2 = ka9Var.k(ka9Var.d.indexOf(childAt));
                    if (la9Var.m1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((vg0) childAt).getImageReceiver();
                    boolean z = imageReceiver.x0;
                    if (k2 >= 0 && k2 < la9Var.a1.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.x0 = true;
                                imageReceiver.v0(false);
                            }
                            oz5 oz5Var2 = (oz5) la9Var.a1.get(k2);
                            if (oz5Var2 != null) {
                                hk4 I = hk4.I(la9Var.P0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = oz5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    hk4.N.b(new e34(I, tL_fileLocationToBeDeprecated, (byte) 22));
                                }
                            }
                        } else if (z) {
                            fo l = imageReceiver.l();
                            if (l != null && (oz5Var = (oz5) la9Var.a1.get(k2)) != null) {
                                l.y(oz5Var.j, false, true);
                            }
                            imageReceiver.x0 = false;
                            imageReceiver.w0();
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
