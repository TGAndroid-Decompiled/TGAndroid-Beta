package defpackage;

import android.view.View;
public final class em9 extends oci {
    public final mm9 a;
    public final om9 b;

    public em9(om9 om9Var, mm9 mm9Var) {
        this.b = om9Var;
        this.a = mm9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.w();
        om9 om9Var = this.b;
        if (z) {
            cm9 cm9Var = om9Var.y3;
            om9Var.A3 = cm9Var.B0;
            om9Var.B3 = cm9Var.C0;
            om9Var.C3 = cm9Var.D0;
            om9Var.setEditTextsLocked(true);
            om9Var.s3();
            om9Var.a3();
            return;
        }
        final int i = om9Var.A3;
        final int i2 = om9Var.B3;
        final int i3 = om9Var.C3;
        om9Var.A3 = -1;
        om9Var.B3 = -1;
        om9Var.C3 = 0;
        boolean z2 = om9Var.D3;
        final float f = om9Var.E3;
        final float f2 = om9Var.F3;
        om9Var.D3 = false;
        om9Var.setEditTextsLocked(false);
        om9Var.a3();
        if (z2) {
            om9Var.post(new Runnable() {
                @Override
                public final void run() {
                    om9 om9Var2 = em9.this.b;
                    for (int i4 = 0; i4 < om9Var2.getChildCount(); i4++) {
                        View childAt = om9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof cq9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            cq9 cq9Var = (cq9) childAt;
                            if (!om9.q4(cq9Var.getEditText(), f3, f4)) {
                                if (cq9Var.l() && om9.q4(cq9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof qj9) {
                            if (om9.q4(((qj9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof vj9) && om9.q4(((vj9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        om9Var2.H4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            om9Var.post(new pl2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = om9Var.findFocus();
            if (findFocus instanceof gk9) {
                om9Var.post(new ck9((gk9) findFocus, (byte) 2));
            }
        }
    }
}
