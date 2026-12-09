package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class i19 implements uqc {
    public final ny8 a;

    public i19(ny8 ny8Var) {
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
        gi7 gi7Var = ny8Var.T0;
        if (gi7Var != null) {
            o19 o19Var = ny8Var.E0;
            if (o19Var != null) {
                i3 = o19Var.j();
            }
            gi7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        ws5 ws5Var;
        ny8 ny8Var = this.a;
        ny8Var.B(f, i);
        if (i2 == 0) {
            int k = ny8Var.E0.k(i);
            ny8Var.getCurrentItemView();
            int childCount = ny8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ny8Var.getChildAt(i3);
                if (childAt instanceof lf0) {
                    o19 o19Var = ny8Var.E0;
                    int k2 = o19Var.k(o19Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((lf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < ny8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            ws5 ws5Var2 = (ws5) ny8Var.X0.get(k2);
                            if (ws5Var2 != null) {
                                hf4 H = hf4.H(ny8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = ws5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    hf4.K.b(new i04(H, tL_fileLocationToBeDeprecated, (byte) 20));
                                }
                            }
                        } else if (z) {
                            fn m = imageReceiver.m();
                            if (m != null && (ws5Var = (ws5) ny8Var.X0.get(k2)) != null) {
                                m.y(ws5Var.j, false, true);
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
