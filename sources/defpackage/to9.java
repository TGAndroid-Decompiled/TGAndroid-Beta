package defpackage;

import android.view.View;
public final class to9 extends o8f {
    public final bp9 a;
    public final dp9 b;

    public to9(dp9 dp9Var, bp9 bp9Var) {
        this.b = dp9Var;
        this.a = bp9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.d();
        dp9 dp9Var = this.b;
        if (z) {
            ro9 ro9Var = dp9Var.v3;
            dp9Var.x3 = ro9Var.B0;
            dp9Var.y3 = ro9Var.C0;
            dp9Var.z3 = ro9Var.D0;
            dp9Var.setEditTextsLocked(true);
            dp9Var.p3();
            dp9Var.X2();
            return;
        }
        final int i = dp9Var.x3;
        final int i2 = dp9Var.y3;
        final int i3 = dp9Var.z3;
        dp9Var.x3 = -1;
        dp9Var.y3 = -1;
        dp9Var.z3 = 0;
        boolean z2 = dp9Var.A3;
        final float f = dp9Var.B3;
        final float f2 = dp9Var.C3;
        dp9Var.A3 = false;
        dp9Var.setEditTextsLocked(false);
        dp9Var.X2();
        if (z2) {
            dp9Var.post(new Runnable() {
                @Override
                public final void run() {
                    dp9 dp9Var2 = to9.this.b;
                    for (int i4 = 0; i4 < dp9Var2.getChildCount(); i4++) {
                        View childAt = dp9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof zs9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            zs9 zs9Var = (zs9) childAt;
                            if (!dp9.n4(zs9Var.getEditText(), f3, f4)) {
                                if (zs9Var.l() && dp9.n4(zs9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof am9) {
                            if (dp9.n4(((am9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof hm9) && dp9.n4(((hm9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        dp9Var2.E4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            dp9Var.post(new ym2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = dp9Var.findFocus();
            if (findFocus instanceof tm9) {
                dp9Var.post(new om9((tm9) findFocus, (byte) 2));
            }
        }
    }
}
