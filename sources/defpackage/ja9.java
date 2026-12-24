package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ja9 implements h5d {
    public final r79 a;

    public ja9(r79 r79Var) {
        this.a = r79Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        r79 r79Var = this.a;
        int i2 = r79Var.s1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            r79Var.s1 = i;
        }
        yp7 yp7Var = r79Var.W0;
        if (yp7Var != null) {
            oa9 oa9Var = r79Var.H0;
            if (oa9Var != null) {
                i3 = oa9Var.j();
            }
            yp7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        xz5 xz5Var;
        r79 r79Var = this.a;
        r79Var.B(f, i);
        if (i2 == 0) {
            int k = r79Var.H0.k(i);
            r79Var.getCurrentItemView();
            int childCount = r79Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = r79Var.getChildAt(i3);
                if (childAt instanceof yg0) {
                    oa9 oa9Var = r79Var.H0;
                    int k2 = oa9Var.k(oa9Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((yg0) childAt).getImageReceiver();
                    boolean z = imageReceiver.x0;
                    if (k2 >= 0 && k2 < r79Var.a1.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.x0 = true;
                                imageReceiver.v0(false);
                            }
                            xz5 xz5Var2 = (xz5) r79Var.a1.get(k2);
                            if (xz5Var2 != null) {
                                ok4 I = ok4.I(r79Var.P0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = xz5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    ok4.N.b(new j34(I, tL_fileLocationToBeDeprecated, (byte) 22));
                                }
                            }
                        } else if (z) {
                            ho l = imageReceiver.l();
                            if (l != null && (xz5Var = (xz5) r79Var.a1.get(k2)) != null) {
                                l.y(xz5Var.j, false, true);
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
