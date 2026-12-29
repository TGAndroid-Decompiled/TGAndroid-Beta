package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class c39 implements yif {
    public final af5 a;

    public c39(af5 af5Var) {
        this.a = af5Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        af5 af5Var = this.a;
        int i2 = af5Var.s1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            af5Var.s1 = i;
        }
        vj7 vj7Var = af5Var.W0;
        if (vj7Var != null) {
            i39 i39Var = af5Var.H0;
            if (i39Var != null) {
                i3 = i39Var.j();
            }
            vj7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        au5 au5Var;
        af5 af5Var = this.a;
        af5Var.B(f, i);
        if (i2 == 0) {
            int k = af5Var.H0.k(i);
            af5Var.getCurrentItemView();
            int childCount = af5Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = af5Var.getChildAt(i3);
                if (childAt instanceof cg0) {
                    i39 i39Var = af5Var.H0;
                    int k2 = i39Var.k(i39Var.d.indexOf(childAt));
                    ImageReceiver imageReceiver = ((cg0) childAt).getImageReceiver();
                    boolean z = imageReceiver.x0;
                    if (k2 >= 0 && k2 < af5Var.a1.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.x0 = true;
                                imageReceiver.u0(false);
                            }
                            au5 au5Var2 = (au5) af5Var.a1.get(k2);
                            if (au5Var2 != null) {
                                pg4 I = pg4.I(af5Var.P0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = au5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    pg4.N.b(new c04(I, tL_fileLocationToBeDeprecated, (byte) 22));
                                }
                            }
                        } else if (z) {
                            rn l = imageReceiver.l();
                            if (l != null && (au5Var = (au5) af5Var.a1.get(k2)) != null) {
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
