package defpackage;

import android.view.View;
public final class ul9 extends s4f {
    public final cm9 a;
    public final em9 b;

    public ul9(em9 em9Var, cm9 cm9Var) {
        this.b = em9Var;
        this.a = cm9Var;
    }

    @Override
    public final void a(boolean z) {
        this.a.i();
        em9 em9Var = this.b;
        if (z) {
            sl9 sl9Var = em9Var.v3;
            em9Var.x3 = sl9Var.B0;
            em9Var.y3 = sl9Var.C0;
            em9Var.z3 = sl9Var.D0;
            em9Var.setEditTextsLocked(true);
            em9Var.m3();
            em9Var.U2();
            return;
        }
        final int i = em9Var.x3;
        final int i2 = em9Var.y3;
        final int i3 = em9Var.z3;
        em9Var.x3 = -1;
        em9Var.y3 = -1;
        em9Var.z3 = 0;
        boolean z2 = em9Var.A3;
        final float f = em9Var.B3;
        final float f2 = em9Var.C3;
        em9Var.A3 = false;
        em9Var.setEditTextsLocked(false);
        em9Var.U2();
        if (z2) {
            em9Var.post(new Runnable() {
                @Override
                public final void run() {
                    em9 em9Var2 = ul9.this.b;
                    for (int i4 = 0; i4 < em9Var2.getChildCount(); i4++) {
                        View childAt = em9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof aq9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            aq9 aq9Var = (aq9) childAt;
                            if (!em9.k4(aq9Var.getEditText(), f3, f4)) {
                                if (aq9Var.l() && em9.k4(aq9Var.getAuthorEditText(), f3, f4)) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (childAt instanceof aj9) {
                            if (em9.k4(((aj9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof hj9) && em9.k4(((hj9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        em9Var2.B4(i5, i3, i2);
                    }
                }
            });
        } else if (i >= 0) {
            em9Var.post(new rl2(this, i, i3, i2, (byte) 3));
        } else {
            View findFocus = em9Var.findFocus();
            if (findFocus instanceof tj9) {
                em9Var.post(new oj9((tj9) findFocus, (byte) 2));
            }
        }
    }
}
