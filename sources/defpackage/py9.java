package defpackage;

import android.view.View;
public final class py9 extends hof {
    public final yy9 a;
    public final az9 b;

    public py9(az9 az9Var, yy9 yy9Var) {
        this.b = az9Var;
        this.a = yy9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.y();
        az9 az9Var = this.b;
        if (z) {
            ny9 ny9Var = az9Var.y3;
            az9Var.A3 = ny9Var.B0;
            az9Var.B3 = ny9Var.C0;
            az9Var.C3 = ny9Var.D0;
            az9Var.setEditTextsLocked(true);
            az9Var.s3();
            az9Var.a3();
            return;
        }
        final int i = az9Var.A3;
        final int i2 = az9Var.B3;
        final int i3 = az9Var.C3;
        az9Var.A3 = -1;
        az9Var.B3 = -1;
        az9Var.C3 = 0;
        boolean z2 = az9Var.D3;
        final float f = az9Var.E3;
        final float f2 = az9Var.F3;
        az9Var.D3 = false;
        az9Var.setEditTextsLocked(false);
        az9Var.a3();
        if (z2) {
            az9Var.post(new Runnable() {
                @Override
                public final void run() {
                    az9 az9Var2 = py9.this.b;
                    for (int i4 = 0; i4 < az9Var2.getChildCount(); i4++) {
                        View childAt = az9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof v2a;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            v2a v2aVar = (v2a) childAt;
                            if (!az9.q4(v2aVar.getEditText(), f3, f4)) {
                                if (v2aVar.l() && az9.q4(v2aVar.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof wv9) {
                            if (az9.q4(((wv9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof dw9) && az9.q4(((dw9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        az9Var2.H4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            az9Var.post(new wp2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = az9Var.findFocus();
            if (findFocus instanceof pw9) {
                az9Var.post(new kw9((pw9) findFocus, (byte) 2));
            }
        }
    }
}
