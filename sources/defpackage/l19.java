package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class l19 implements bff {
    public final ye5 a;

    public l19(ye5 ye5Var) {
        this.a = ye5Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        ye5 ye5Var = this.a;
        int i2 = ye5Var.s1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            ye5Var.s1 = i;
        }
        qi7 qi7Var = ye5Var.W0;
        if (qi7Var != null) {
            r19 r19Var = ye5Var.H0;
            if (r19Var != null) {
                i3 = r19Var.j();
            }
            qi7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        yt5 yt5Var;
        ye5 ye5Var = this.a;
        ye5Var.B(f, i);
        if (i2 == 0) {
            int k = ye5Var.H0.k(i);
            ye5Var.getCurrentItemView();
            int childCount = ye5Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ye5Var.getChildAt(i3);
                if (childAt instanceof cg0) {
                    r19 r19Var = ye5Var.H0;
                    int k2 = r19Var.k(r19Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((cg0) childAt).getImageReceiver();
                    boolean z = imageReceiver.x0;
                    if (k2 >= 0 && k2 < ye5Var.a1.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.x0 = true;
                                imageReceiver.u0(false);
                            }
                            yt5 yt5Var2 = (yt5) ye5Var.a1.get(k2);
                            if (yt5Var2 != null) {
                                og4 I = og4.I(ye5Var.P0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = yt5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    og4.N.b(new b04(I, tL_fileLocationToBeDeprecated, (byte) 22));
                                }
                            }
                        } else if (z) {
                            rn l = imageReceiver.l();
                            if (l != null && (yt5Var = (yt5) ye5Var.a1.get(k2)) != null) {
                                l.y(yt5Var.j, false, true);
                            }
                            imageReceiver.x0 = false;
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
