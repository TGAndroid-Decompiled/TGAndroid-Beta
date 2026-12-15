package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class c29 implements lsc {
    public final k29 a;

    public c29(k29 k29Var) {
        this.a = k29Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        k29 k29Var = this.a;
        int i2 = k29Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            k29Var.p1 = i;
        }
        ti7 ti7Var = k29Var.T0;
        if (ti7Var != null) {
            j29 j29Var = k29Var.E0;
            if (j29Var != null) {
                i3 = j29Var.j();
            }
            ti7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        st5 st5Var;
        k29 k29Var = this.a;
        k29Var.B(f, i);
        if (i2 == 0) {
            int k = k29Var.E0.k(i);
            if (k29Var.j1) {
                k--;
            }
            k29Var.getCurrentItemView();
            int childCount = k29Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = k29Var.getChildAt(i3);
                if (childAt instanceof mf0) {
                    j29 j29Var = k29Var.E0;
                    int k2 = j29Var.k(j29Var.d.indexOf(childAt));
                    if (k29Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((mf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < k29Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            st5 st5Var2 = (st5) k29Var.X0.get(k2);
                            if (st5Var2 != null) {
                                wf4 H = wf4.H(k29Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = st5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    wf4.K.b(new z24(H, tL_fileLocationToBeDeprecated, (byte) 18));
                                }
                            }
                        } else if (z) {
                            fn m = imageReceiver.m();
                            if (m != null && (st5Var = (st5) k29Var.X0.get(k2)) != null) {
                                m.y(st5Var.j, false, true);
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
