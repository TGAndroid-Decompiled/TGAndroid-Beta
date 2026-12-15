package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class d29 implements lsc {
    public final iz8 a;

    public d29(iz8 iz8Var) {
        this.a = iz8Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        iz8 iz8Var = this.a;
        int i2 = iz8Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            iz8Var.p1 = i;
        }
        ti7 ti7Var = iz8Var.T0;
        if (ti7Var != null) {
            j29 j29Var = iz8Var.E0;
            if (j29Var != null) {
                i3 = j29Var.j();
            }
            ti7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        st5 st5Var;
        iz8 iz8Var = this.a;
        iz8Var.B(f, i);
        if (i2 == 0) {
            int k = iz8Var.E0.k(i);
            iz8Var.getCurrentItemView();
            int childCount = iz8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = iz8Var.getChildAt(i3);
                if (childAt instanceof mf0) {
                    j29 j29Var = iz8Var.E0;
                    int k2 = j29Var.k(j29Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((mf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < iz8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            st5 st5Var2 = (st5) iz8Var.X0.get(k2);
                            if (st5Var2 != null) {
                                wf4 H = wf4.H(iz8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = st5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    wf4.K.b(new z24(H, tL_fileLocationToBeDeprecated, (byte) 18));
                                }
                            }
                        } else if (z) {
                            fn m = imageReceiver.m();
                            if (m != null && (st5Var = (st5) iz8Var.X0.get(k2)) != null) {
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
