package defpackage;

import android.view.View;
public final class ar9 extends nbf {
    public final ir9 a;
    public final kr9 b;

    public ar9(kr9 kr9Var, ir9 ir9Var) {
        this.b = kr9Var;
        this.a = ir9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.n();
        kr9 kr9Var = this.b;
        if (z) {
            yq9 yq9Var = kr9Var.w3;
            kr9Var.y3 = yq9Var.B0;
            kr9Var.z3 = yq9Var.C0;
            kr9Var.A3 = yq9Var.D0;
            kr9Var.setEditTextsLocked(true);
            kr9Var.q3();
            kr9Var.Y2();
            return;
        }
        final int i = kr9Var.y3;
        final int i2 = kr9Var.z3;
        final int i3 = kr9Var.A3;
        kr9Var.y3 = -1;
        kr9Var.z3 = -1;
        kr9Var.A3 = 0;
        boolean z2 = kr9Var.B3;
        final float f = kr9Var.C3;
        final float f2 = kr9Var.D3;
        kr9Var.B3 = false;
        kr9Var.setEditTextsLocked(false);
        kr9Var.Y2();
        if (z2) {
            kr9Var.post(new Runnable() {
                @Override
                public final void run() {
                    kr9 kr9Var2 = ar9.this.b;
                    for (int i4 = 0; i4 < kr9Var2.getChildCount(); i4++) {
                        View childAt = kr9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof gv9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            gv9 gv9Var = (gv9) childAt;
                            if (!kr9.o4(gv9Var.getEditText(), f3, f4)) {
                                if (gv9Var.l() && kr9.o4(gv9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof fo9) {
                            if (kr9.o4(((fo9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof mo9) && kr9.o4(((mo9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        kr9Var2.F4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            kr9Var.post(new tn2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = kr9Var.findFocus();
            if (findFocus instanceof zo9) {
                kr9Var.post(new to9((zo9) findFocus, (byte) 2));
            }
        }
    }
}
