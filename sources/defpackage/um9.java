package defpackage;

import android.view.View;
public final class um9 extends s5f {
    public final cn9 a;
    public final en9 b;

    public um9(en9 en9Var, cn9 cn9Var) {
        this.b = en9Var;
        this.a = cn9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.d();
        en9 en9Var = this.b;
        if (z) {
            sm9 sm9Var = en9Var.v3;
            en9Var.x3 = sm9Var.B0;
            en9Var.y3 = sm9Var.C0;
            en9Var.z3 = sm9Var.D0;
            en9Var.setEditTextsLocked(true);
            en9Var.p3();
            en9Var.X2();
            return;
        }
        final int i = en9Var.x3;
        final int i2 = en9Var.y3;
        final int i3 = en9Var.z3;
        en9Var.x3 = -1;
        en9Var.y3 = -1;
        en9Var.z3 = 0;
        boolean z2 = en9Var.A3;
        final float f = en9Var.B3;
        final float f2 = en9Var.C3;
        en9Var.A3 = false;
        en9Var.setEditTextsLocked(false);
        en9Var.X2();
        if (z2) {
            en9Var.post(new Runnable() {
                @Override
                public final void run() {
                    en9 en9Var2 = um9.this.b;
                    for (int i4 = 0; i4 < en9Var2.getChildCount(); i4++) {
                        View childAt = en9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof ar9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            ar9 ar9Var = (ar9) childAt;
                            if (!en9.n4(ar9Var.getEditText(), f3, f4)) {
                                if (ar9Var.l() && en9.n4(ar9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof ak9) {
                            if (en9.n4(((ak9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof hk9) && en9.n4(((hk9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        en9Var2.E4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            en9Var.post(new km2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = en9Var.findFocus();
            if (findFocus instanceof tk9) {
                en9Var.post(new ok9((tk9) findFocus, (byte) 2));
            }
        }
    }
}
