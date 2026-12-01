package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class nx8 implements cnc {
    public final yu8 a;

    public nx8(yu8 yu8Var) {
        this.a = yu8Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        yu8 yu8Var = this.a;
        int i2 = yu8Var.p1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            yu8Var.p1 = i;
        }
        of7 of7Var = yu8Var.T0;
        if (of7Var != null) {
            sx8 sx8Var = yu8Var.E0;
            if (sx8Var != null) {
                i3 = sx8Var.j();
            }
            of7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        iq5 iq5Var;
        yu8 yu8Var = this.a;
        yu8Var.B(f, i);
        if (i2 == 0) {
            int k = yu8Var.E0.k(i);
            yu8Var.getCurrentItemView();
            int childCount = yu8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = yu8Var.getChildAt(i3);
                if (childAt instanceof ne0) {
                    sx8 sx8Var = yu8Var.E0;
                    int k2 = sx8Var.k(sx8Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((ne0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < yu8Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            iq5 iq5Var2 = (iq5) yu8Var.X0.get(k2);
                            if (iq5Var2 != null) {
                                ud4 H = ud4.H(yu8Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = iq5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    ud4.K.c(new h14(H, tL_fileLocationToBeDeprecated, (byte) 17));
                                }
                            }
                        } else if (z) {
                            km m = imageReceiver.m();
                            if (m != null && (iq5Var = (iq5) yu8Var.X0.get(k2)) != null) {
                                m.y(iq5Var.j, false, true);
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
