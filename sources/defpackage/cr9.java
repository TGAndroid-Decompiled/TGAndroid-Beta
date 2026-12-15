package defpackage;

import android.view.View;
public final class cr9 extends pbf {
    public final kr9 a;
    public final mr9 b;

    public cr9(mr9 mr9Var, kr9 kr9Var) {
        this.b = mr9Var;
        this.a = kr9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.n();
        mr9 mr9Var = this.b;
        if (z) {
            ar9 ar9Var = mr9Var.w3;
            mr9Var.y3 = ar9Var.B0;
            mr9Var.z3 = ar9Var.C0;
            mr9Var.A3 = ar9Var.D0;
            mr9Var.setEditTextsLocked(true);
            mr9Var.q3();
            mr9Var.Y2();
            return;
        }
        final int i = mr9Var.y3;
        final int i2 = mr9Var.z3;
        final int i3 = mr9Var.A3;
        mr9Var.y3 = -1;
        mr9Var.z3 = -1;
        mr9Var.A3 = 0;
        boolean z2 = mr9Var.B3;
        final float f = mr9Var.C3;
        final float f2 = mr9Var.D3;
        mr9Var.B3 = false;
        mr9Var.setEditTextsLocked(false);
        mr9Var.Y2();
        if (z2) {
            mr9Var.post(new Runnable() {
                @Override
                public final void run() {
                    mr9 mr9Var2 = cr9.this.b;
                    for (int i4 = 0; i4 < mr9Var2.getChildCount(); i4++) {
                        View childAt = mr9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof jv9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            jv9 jv9Var = (jv9) childAt;
                            if (!mr9.o4(jv9Var.getEditText(), f3, f4)) {
                                if (jv9Var.l() && mr9.o4(jv9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof ho9) {
                            if (mr9.o4(((ho9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof oo9) && mr9.o4(((oo9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        mr9Var2.F4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            mr9Var.post(new tn2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = mr9Var.findFocus();
            if (findFocus instanceof bp9) {
                mr9Var.post(new vo9((bp9) findFocus, (byte) 2));
            }
        }
    }
}
