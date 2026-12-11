package defpackage;

import android.view.View;
public final class sp9 extends h9f {
    public final aq9 a;
    public final cq9 b;

    public sp9(cq9 cq9Var, aq9 aq9Var) {
        this.b = cq9Var;
        this.a = aq9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.f();
        cq9 cq9Var = this.b;
        if (z) {
            qp9 qp9Var = cq9Var.w3;
            cq9Var.y3 = qp9Var.B0;
            cq9Var.z3 = qp9Var.C0;
            cq9Var.A3 = qp9Var.D0;
            cq9Var.setEditTextsLocked(true);
            cq9Var.q3();
            cq9Var.Y2();
            return;
        }
        final int i = cq9Var.y3;
        final int i2 = cq9Var.z3;
        final int i3 = cq9Var.A3;
        cq9Var.y3 = -1;
        cq9Var.z3 = -1;
        cq9Var.A3 = 0;
        boolean z2 = cq9Var.B3;
        final float f = cq9Var.C3;
        final float f2 = cq9Var.D3;
        cq9Var.B3 = false;
        cq9Var.setEditTextsLocked(false);
        cq9Var.Y2();
        if (z2) {
            cq9Var.post(new Runnable() {
                @Override
                public final void run() {
                    cq9 cq9Var2 = sp9.this.b;
                    for (int i4 = 0; i4 < cq9Var2.getChildCount(); i4++) {
                        View childAt = cq9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof xt9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            xt9 xt9Var = (xt9) childAt;
                            if (!cq9.o4(xt9Var.getEditText(), f3, f4)) {
                                if (xt9Var.l() && cq9.o4(xt9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof wm9) {
                            if (cq9.o4(((wm9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof dn9) && cq9.o4(((dn9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        cq9Var2.F4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            cq9Var.post(new hn2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = cq9Var.findFocus();
            if (findFocus instanceof pn9) {
                cq9Var.post(new kn9((pn9) findFocus, (byte) 2));
            }
        }
    }
}
