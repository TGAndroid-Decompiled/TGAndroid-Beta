package defpackage;

import android.view.View;
public final class nk9 extends z2f {
    public final vk9 a;
    public final xk9 b;

    public nk9(xk9 xk9Var, vk9 vk9Var) {
        this.b = xk9Var;
        this.a = vk9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.f();
        xk9 xk9Var = this.b;
        if (z) {
            lk9 lk9Var = xk9Var.v3;
            xk9Var.x3 = lk9Var.B0;
            xk9Var.y3 = lk9Var.C0;
            xk9Var.z3 = lk9Var.D0;
            xk9Var.setEditTextsLocked(true);
            xk9Var.m3();
            xk9Var.U2();
            return;
        }
        final int i = xk9Var.x3;
        final int i2 = xk9Var.y3;
        final int i3 = xk9Var.z3;
        xk9Var.x3 = -1;
        xk9Var.y3 = -1;
        xk9Var.z3 = 0;
        boolean z2 = xk9Var.A3;
        final float f = xk9Var.B3;
        final float f2 = xk9Var.C3;
        xk9Var.A3 = false;
        xk9Var.setEditTextsLocked(false);
        xk9Var.U2();
        if (z2) {
            xk9Var.post(new Runnable() {
                @Override
                public final void run() {
                    xk9 xk9Var2 = nk9.this.b;
                    for (int i4 = 0; i4 < xk9Var2.getChildCount(); i4++) {
                        View childAt = xk9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof so9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            so9 so9Var = (so9) childAt;
                            if (!xk9.k4(so9Var.getEditText(), f3, f4)) {
                                if (so9Var.l() && xk9.k4(so9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof th9) {
                            if (xk9.k4(((th9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof ai9) && xk9.k4(((ai9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        xk9Var2.B4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            xk9Var.post(new ql2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = xk9Var.findFocus();
            if (findFocus instanceof mi9) {
                xk9Var.post(new hi9((mi9) findFocus, (byte) 2));
            }
        }
    }
}
