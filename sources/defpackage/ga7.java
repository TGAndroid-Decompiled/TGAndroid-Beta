package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ga7 extends sy0 {
    public final bg0 k1;
    public final boolean l1;
    public final boolean m1;
    public final m08 n1;
    public final EditTextBoldCursor o1;
    public final yc p1;
    public final k61 q1;
    public final xo r1;
    public final wk s1;
    public final wk t1;
    public wk u1;
    public long v1;
    public int w1;
    public boolean x1;
    public final fn2[] y1;
    public boolean z1;

    public ga7(android.content.Context r39, int r40, long r41, defpackage.ha7 r43, defpackage.wu1 r44, defpackage.wue r45, int r46, defpackage.yjf r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga7.<init>(android.content.Context, int, long, ha7, wu1, wue, int, yjf):void");
    }

    public static String A0(long j) {
        if (j <= 0) {
            return rf6.M0(2131746623, null);
        }
        String x = rf6.x(j, true);
        if (!x.isEmpty()) {
            return Character.toUpperCase(x.charAt(0)) + x.substring(1);
        }
        return x;
    }

    public final void B0(wk wkVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        wk wkVar2 = this.u1;
        int i2 = this.w1;
        this.w1 = 0;
        if (wkVar != null) {
            this.u1 = wkVar;
            i = 0;
        } else {
            wkVar = wk.j(0L, xk.a);
            this.u1 = wkVar;
            i = this.w1 | 1;
            this.w1 = i;
        }
        if (this.t1.b < wkVar.b) {
            this.w1 = i | 4;
        }
        if (!wkVar.l() && this.s1.b > this.u1.b) {
            this.w1 |= 2;
        }
        if (!z2 && wkVar2.b == this.u1.b) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && i2 == this.w1) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            m08 m08Var = this.n1;
            if (this.w1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            m08Var.a(f);
            m08 m08Var2 = this.n1;
            int i3 = this.w1;
            if ((i3 & 4) != 0) {
                m08Var2.setText(rf6.a0(null, null, 2131743831, this.t1.g()));
            } else if ((i3 & 2) != 0) {
                m08Var2.setText(rf6.a0(null, null, 2131743830, this.s1.g()));
            } else {
                m08Var2.setText(rf6.M0(2131746608, null));
            }
        }
        if (z4 || z5) {
            k61 k61Var = this.q1;
            if (!this.m1) {
                if (!this.u1.l()) {
                    k61Var.i(n2b.h1(false, rf6.a0(null, null, 2131746612, rf6.E(this.u1.a(), ',')), this.y1), z3, true);
                } else {
                    k61Var.i(rf6.M0(2131746613, null), z3, true);
                }
            } else {
                k61Var.i(rf6.M0(2131746614, null), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            wj0.h();
            sb.append(wj0.f("USD", 2, (long) (this.u1.c() * gg7.w1(this.a).r4.K3.i * 1.0E-5d * 100.0d), false));
            this.r1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.u1.b();
            this.o1.setText(b);
            this.o1.setSelection(b.length());
        }
    }

    @Override
    public final boolean P(float f, float f2) {
        bg0 bg0Var;
        if (this.x1 && (bg0Var = this.k1) != null && f >= bg0Var.getX() && f <= bg0Var.getX() + bg0Var.getWidth() && f2 >= bg0Var.getY() && f2 <= bg0Var.getY() + bg0Var.getHeight()) {
            return false;
        }
        return super.P(f, f2);
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        y0();
    }

    @Override
    public final void i0() {
        this.z1 = true;
        y0();
    }

    @Override
    public final void show() {
        super.show();
        pm.i3(new pt6(this, (byte) 10), 50L);
    }

    public final void y0() {
        boolean z;
        float f;
        boolean z2 = this.z1;
        bg0 bg0Var = this.k1;
        if (z2 && !this.L && bg0Var != null && this.b.getY() > pm.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.x1 != z) {
            this.x1 = z;
            if (bg0Var != null) {
                bg0Var.setEnabled(z);
                bg0Var.setClickable(z);
                ViewPropertyAnimator animate = bg0Var.animate();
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
                qp8.t(scaleY, f3, 180L);
            }
        }
    }

    public final void z0(boolean z) {
        boolean z2;
        if (this.w1 == 0 && (this.u1.b >= 0 || this.v1 > 0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        k61 k61Var = this.q1;
        if (k61Var.h0 != z2) {
            k61Var.setEnabled(z2);
            k61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = k61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                qp8.t(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            k61Var.setAlpha(f);
        }
    }
}
