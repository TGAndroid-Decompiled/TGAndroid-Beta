package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class pz8 implements tpc {
    public final wz8 a;

    public pz8(wz8 wz8Var) {
        this.a = wz8Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        wz8 wz8Var = this.a;
        int i2 = wz8Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            wz8Var.p1 = i;
        }
        tg7 tg7Var = wz8Var.T0;
        if (tg7Var != null) {
            vz8 vz8Var = wz8Var.E0;
            if (vz8Var != null) {
                i3 = vz8Var.j();
            }
            tg7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        lr5 lr5Var;
        wz8 wz8Var = this.a;
        wz8Var.B(f, i);
        if (i2 == 0) {
            int k = wz8Var.E0.k(i);
            if (wz8Var.j1) {
                k--;
            }
            wz8Var.getCurrentItemView();
            int childCount = wz8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = wz8Var.getChildAt(i3);
                if (childAt instanceof bf0) {
                    vz8 vz8Var = wz8Var.E0;
                    int k2 = vz8Var.k(vz8Var.d.indexOf(childAt));
                    if (wz8Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((bf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < wz8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            lr5 lr5Var2 = (lr5) wz8Var.X0.get(k2);
                            if (lr5Var2 != null) {
                                ze4 H = ze4.H(wz8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = lr5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    ze4.K.b(new d24(H, tL_fileLocationToBeDeprecated, (byte) 19));
                                }
                            }
                        } else if (z) {
                            tm m = imageReceiver.m();
                            if (m != null && (lr5Var = (lr5) wz8Var.X0.get(k2)) != null) {
                                m.y(lr5Var.j, false, true);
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
