package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class r39 implements wvc {
    public final a19 a;

    public r39(a19 a19Var) {
        this.a = a19Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        a19 a19Var = this.a;
        int i2 = a19Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            a19Var.p1 = i;
        }
        yj7 yj7Var = a19Var.T0;
        if (yj7Var != null) {
            x39 x39Var = a19Var.E0;
            if (x39Var != null) {
                i3 = x39Var.j();
            }
            yj7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        gu5 gu5Var;
        a19 a19Var = this.a;
        a19Var.B(f, i);
        if (i2 == 0) {
            int k = a19Var.E0.k(i);
            a19Var.getCurrentItemView();
            int childCount = a19Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = a19Var.getChildAt(i3);
                if (childAt instanceof mf0) {
                    x39 x39Var = a19Var.E0;
                    int k2 = x39Var.k(x39Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((mf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < a19Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.u0(false);
                            }
                            gu5 gu5Var2 = (gu5) a19Var.X0.get(k2);
                            if (gu5Var2 != null) {
                                uf4 I = uf4.I(a19Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = gu5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    uf4.K.b(new z24(I, tL_fileLocationToBeDeprecated, (byte) 18));
                                }
                            }
                        } else if (z) {
                            fn l = imageReceiver.l();
                            if (l != null && (gu5Var = (gu5) a19Var.X0.get(k2)) != null) {
                                l.y(gu5Var.j, false, true);
                            }
                            imageReceiver.u0 = false;
                            imageReceiver.v0();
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
