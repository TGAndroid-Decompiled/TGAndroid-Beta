package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class dv8 implements ukc {
    public final kv8 a;

    public dv8(kv8 kv8Var) {
        this.a = kv8Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        kv8 kv8Var = this.a;
        int i2 = kv8Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            kv8Var.p1 = i;
        }
        ld7 ld7Var = kv8Var.T0;
        if (ld7Var != null) {
            jv8 jv8Var = kv8Var.E0;
            if (jv8Var != null) {
                i3 = jv8Var.j();
            }
            ld7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        io5 io5Var;
        kv8 kv8Var = this.a;
        kv8Var.B(f, i);
        if (i2 == 0) {
            int k = kv8Var.E0.k(i);
            if (kv8Var.j1) {
                k--;
            }
            kv8Var.getCurrentItemView();
            int childCount = kv8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = kv8Var.getChildAt(i3);
                if (childAt instanceof de0) {
                    jv8 jv8Var = kv8Var.E0;
                    int k2 = jv8Var.k(jv8Var.d.indexOf(childAt));
                    if (kv8Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((de0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < kv8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            io5 io5Var2 = (io5) kv8Var.X0.get(k2);
                            if (io5Var2 != null) {
                                tc4 H = tc4.H(kv8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = io5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    tc4.K.c(new ey3(H, tL_fileLocationToBeDeprecated, (byte) 18));
                                }
                            }
                        } else if (z) {
                            km m = imageReceiver.m();
                            if (m != null && (io5Var = (io5) kv8Var.X0.get(k2)) != null) {
                                m.y(io5Var.j, false, true);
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
