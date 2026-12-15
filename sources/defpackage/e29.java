package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class e29 implements nsc {
    public final jz8 a;

    public e29(jz8 jz8Var) {
        this.a = jz8Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        jz8 jz8Var = this.a;
        int i2 = jz8Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            jz8Var.p1 = i;
        }
        ui7 ui7Var = jz8Var.T0;
        if (ui7Var != null) {
            k29 k29Var = jz8Var.E0;
            if (k29Var != null) {
                i3 = k29Var.j();
            }
            ui7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        tt5 tt5Var;
        jz8 jz8Var = this.a;
        jz8Var.B(f, i);
        if (i2 == 0) {
            int k = jz8Var.E0.k(i);
            jz8Var.getCurrentItemView();
            int childCount = jz8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = jz8Var.getChildAt(i3);
                if (childAt instanceof mf0) {
                    k29 k29Var = jz8Var.E0;
                    int k2 = k29Var.k(k29Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((mf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < jz8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            tt5 tt5Var2 = (tt5) jz8Var.X0.get(k2);
                            if (tt5Var2 != null) {
                                xf4 H = xf4.H(jz8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = tt5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    xf4.K.b(new a34(H, tL_fileLocationToBeDeprecated, (byte) 18));
                                }
                            }
                        } else if (z) {
                            fn m = imageReceiver.m();
                            if (m != null && (tt5Var = (tt5) jz8Var.X0.get(k2)) != null) {
                                m.y(tt5Var.j, false, true);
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
