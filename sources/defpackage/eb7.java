package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class eb7 extends ly0 {
    public final gf0 h1;
    public final boolean i1;
    public final boolean j1;
    public final iz7 k1;
    public final EditTextBoldCursor l1;
    public final wt0 m1;
    public final b61 n1;
    public final vn o1;
    public final wj p1;
    public final wj q1;
    public wj r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final no2[] v1;
    public boolean w1;

    public eb7(android.content.Context r38, int r39, long r40, defpackage.fb7 r42, defpackage.cw1 r43, defpackage.stb r44, int r45, defpackage.qic r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb7.<init>(android.content.Context, int, long, fb7, cw1, stb, int, qic):void");
    }

    public static String A0(long j) {
        if (j <= 0) {
            return qf6.M0(2131746806, null);
        }
        String x = qf6.x(j, true);
        if (!x.isEmpty()) {
            return Character.toUpperCase(x.charAt(0)) + x.substring(1);
        }
        return x;
    }

    public final void B0(wj wjVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        wj wjVar2 = this.r1;
        int i2 = this.t1;
        this.t1 = 0;
        if (wjVar != null) {
            this.r1 = wjVar;
            i = 0;
        } else {
            wjVar = wj.j(0L, xj.a);
            this.r1 = wjVar;
            i = this.t1 | 1;
            this.t1 = i;
        }
        if (this.q1.b < wjVar.b) {
            this.t1 = i | 4;
        }
        if (!wjVar.l() && this.p1.b > this.r1.b) {
            this.t1 |= 2;
        }
        if (!z2 && wjVar2.b == this.r1.b) {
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
            iz7 iz7Var = this.k1;
            if (this.t1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            iz7Var.a(f);
            iz7 iz7Var2 = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                iz7Var2.setText(qf6.a0(null, null, 2131744054, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                iz7Var2.setText(qf6.a0(null, null, 2131744053, this.p1.g()));
            } else {
                iz7Var2.setText(qf6.M0(2131746791, null));
            }
        }
        if (z4 || z5) {
            b61 b61Var = this.n1;
            if (!this.j1) {
                if (!this.r1.l()) {
                    b61Var.i(f5b.Z0(false, qf6.a0(null, null, 2131746795, qf6.E(this.r1.a(), ',')), this.v1), z3, true);
                } else {
                    b61Var.i(qf6.M0(2131746796, null), z3, true);
                }
            } else {
                b61Var.i(qf6.M0(2131746797, null), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            bj0.h();
            sb.append(bj0.f("USD", 2, (long) (this.r1.c() * ah7.s1(this.a).n4.C3.i * 1.0E-5d * 100.0d), false));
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
        gf0 gf0Var;
        if (this.u1 && (gf0Var = this.h1) != null && f >= gf0Var.getX() && f <= gf0Var.getX() + gf0Var.getWidth() && f2 >= gf0Var.getY() && f2 <= gf0Var.getY() + gf0Var.getHeight()) {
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
        pl.f3(new rc6(this, (byte) 29), 50L);
    }

    public final void y0() {
        boolean z;
        float f;
        boolean z2 = this.w1;
        gf0 gf0Var = this.h1;
        if (z2 && !this.I && gf0Var != null && this.b.getY() > pl.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.u1 != z) {
            this.u1 = z;
            if (gf0Var != null) {
                gf0Var.setEnabled(z);
                gf0Var.setClickable(z);
                ViewPropertyAnimator animate = gf0Var.animate();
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
                op8.s(scaleY, f3, 180L);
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
        b61 b61Var = this.n1;
        if (b61Var.e0 != z2) {
            b61Var.setEnabled(z2);
            b61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = b61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                op8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            b61Var.setAlpha(f);
        }
    }
}
