package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class b39 implements yif {
    public final j39 a;

    public b39(j39 j39Var) {
        this.a = j39Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        j39 j39Var = this.a;
        int i2 = j39Var.s1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            j39Var.s1 = i;
        }
        vj7 vj7Var = j39Var.W0;
        if (vj7Var != null) {
            i39 i39Var = j39Var.H0;
            if (i39Var != null) {
                i3 = i39Var.j();
            }
            vj7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        au5 au5Var;
        j39 j39Var = this.a;
        j39Var.B(f, i);
        if (i2 == 0) {
            int k = j39Var.H0.k(i);
            if (j39Var.m1) {
                k--;
            }
            j39Var.getCurrentItemView();
            int childCount = j39Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = j39Var.getChildAt(i3);
                if (childAt instanceof cg0) {
                    i39 i39Var = j39Var.H0;
                    int k2 = i39Var.k(i39Var.d.indexOf(childAt));
                    if (j39Var.m1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((cg0) childAt).getImageReceiver();
                    boolean z = imageReceiver.x0;
                    if (k2 >= 0 && k2 < j39Var.a1.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.x0 = true;
                                imageReceiver.u0(false);
                            }
                            au5 au5Var2 = (au5) j39Var.a1.get(k2);
                            if (au5Var2 != null) {
                                pg4 I = pg4.I(j39Var.P0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = au5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    pg4.N.b(new c04(I, tL_fileLocationToBeDeprecated, (byte) 22));
                                }
                            }
                        } else if (z) {
                            rn l = imageReceiver.l();
                            if (l != null && (au5Var = (au5) j39Var.a1.get(k2)) != null) {
                                l.y(au5Var.j, false, true);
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
