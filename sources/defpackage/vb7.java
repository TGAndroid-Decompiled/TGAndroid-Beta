package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class vb7 extends qy0 {
    public final lf0 h1;
    public final boolean i1;
    public final boolean j1;
    public final x08 k1;
    public final EditTextBoldCursor l1;
    public final bu0 m1;
    public final g61 n1;
    public final ao o1;
    public final ck p1;
    public final ck q1;
    public ck r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final ro2[] v1;
    public boolean w1;

    public vb7(android.content.Context r38, int r39, long r40, defpackage.wb7 r42, defpackage.gw1 r43, defpackage.nvb r44, int r45, defpackage.mkc r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vb7.<init>(android.content.Context, int, long, wb7, gw1, nvb, int, mkc):void");
    }

    public static String A0(long j) {
        if (j <= 0) {
            return fg6.M0(2131746767, null);
        }
        String x = fg6.x(j, true);
        if (!x.isEmpty()) {
            return Character.toUpperCase(x.charAt(0)) + x.substring(1);
        }
        return x;
    }

    public final void B0(ck ckVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        ck ckVar2 = this.r1;
        int i2 = this.t1;
        this.t1 = 0;
        if (ckVar != null) {
            this.r1 = ckVar;
            i = 0;
        } else {
            ckVar = ck.j(0L, dk.a);
            this.r1 = ckVar;
            i = this.t1 | 1;
            this.t1 = i;
        }
        if (this.q1.b < ckVar.b) {
            this.t1 = i | 4;
        }
        if (!ckVar.l() && this.p1.b > this.r1.b) {
            this.t1 |= 2;
        }
        if (!z2 && ckVar2.b == this.r1.b) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && i2 == this.t1) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            x08 x08Var = this.k1;
            if (this.t1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            x08Var.a(f);
            x08 x08Var2 = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                x08Var2.setText(fg6.a0(null, null, 2131744013, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                x08Var2.setText(fg6.a0(null, null, 2131744012, this.p1.g()));
            } else {
                x08Var2.setText(fg6.M0(2131746752, null));
            }
        }
        if (z4 || z5) {
            g61 g61Var = this.n1;
            if (!this.j1) {
                if (!this.r1.l()) {
                    g61Var.i(c7b.Z0(false, fg6.a0(null, null, 2131746756, fg6.E(this.r1.a(), ',')), this.v1), z3, true);
                } else {
                    g61Var.i(fg6.M0(2131746757, null), z3, true);
                }
            } else {
                g61Var.i(fg6.M0(2131746758, null), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            gj0.h();
            sb.append(gj0.f("USD", 2, (long) (this.r1.c() * qh7.s1(this.a).n4.D3.i * 1.0E-5d * 100.0d), false));
            this.o1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.r1.b();
            this.l1.setText(b);
            this.l1.setSelection(b.length());
        }
    }

    @Override
    public final boolean R(float f, float f2) {
        lf0 lf0Var;
        if (this.u1 && (lf0Var = this.h1) != null && f >= lf0Var.getX() && f <= lf0Var.getX() + lf0Var.getWidth() && f2 >= lf0Var.getY() && f2 <= lf0Var.getY() + lf0Var.getHeight()) {
            return false;
        }
        return super.R(f, f2);
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        y0();
    }

    @Override
    public final void i0() {
        this.w1 = true;
        y0();
    }

    @Override
    public final void show() {
        super.show();
        ul.f3(new ub7(this, (byte) 0), 50L);
    }

    public final void y0() {
        boolean z;
        float f;
        boolean z2 = this.w1;
        lf0 lf0Var = this.h1;
        if (z2 && !this.I && lf0Var != null && this.b.getY() > ul.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.u1 != z) {
            this.u1 = z;
            if (lf0Var != null) {
                lf0Var.setEnabled(z);
                lf0Var.setClickable(z);
                ViewPropertyAnimator animate = lf0Var.animate();
                float f2 = 0.6f;
                float f3 = 1.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.6f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f);
                if (z) {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f2);
                if (!z) {
                    f3 = 0.0f;
                }
                er8.s(scaleY, f3, 180L);
            }
        }
    }

    public final void z0(boolean z) {
        boolean z2;
        if (this.t1 == 0 && (this.r1.b >= 0 || this.s1 > 0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        g61 g61Var = this.n1;
        if (g61Var.e0 != z2) {
            g61Var.setEnabled(z2);
            g61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = g61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                er8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            g61Var.setAlpha(f);
        }
    }
}
