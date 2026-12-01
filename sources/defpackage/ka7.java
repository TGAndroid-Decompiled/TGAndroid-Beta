package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ka7 extends yx0 {
    public final se0 h1;
    public final boolean i1;
    public final boolean j1;
    public final ry7 k1;
    public final EditTextBoldCursor l1;
    public final jt0 m1;
    public final o51 n1;
    public final hn o1;
    public final nj p1;
    public final nj q1;
    public nj r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final zn2[] v1;
    public boolean w1;

    public ka7(android.content.Context r38, int r39, long r40, defpackage.la7 r42, defpackage.ov1 r43, defpackage.ysb r44, int r45, defpackage.shc r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ka7.<init>(android.content.Context, int, long, la7, ov1, ysb, int, shc):void");
    }

    public static String A0(long j) {
        if (j <= 0) {
            return ve6.M0(2131746811, null);
        }
        String x = ve6.x(j, true);
        if (!x.isEmpty()) {
            return Character.toUpperCase(x.charAt(0)) + x.substring(1);
        }
        return x;
    }

    public final void B0(nj njVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        nj njVar2 = this.r1;
        int i2 = this.t1;
        this.t1 = 0;
        if (njVar != null) {
            this.r1 = njVar;
            i = 0;
        } else {
            njVar = nj.j(0L, oj.a);
            this.r1 = njVar;
            i = this.t1 | 1;
            this.t1 = i;
        }
        if (this.q1.b < njVar.b) {
            this.t1 = i | 4;
        }
        if (!njVar.l() && this.p1.b > this.r1.b) {
            this.t1 |= 2;
        }
        if (!z2 && njVar2.b == this.r1.b) {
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
            ry7 ry7Var = this.k1;
            if (this.t1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            ry7Var.a(f);
            ry7 ry7Var2 = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                ry7Var2.setText(ve6.a0(null, null, 2131744063, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                ry7Var2.setText(ve6.a0(null, null, 2131744062, this.p1.g()));
            } else {
                ry7Var2.setText(ve6.M0(2131746796, null));
            }
        }
        if (z4 || z5) {
            o51 o51Var = this.n1;
            if (!this.j1) {
                if (!this.r1.l()) {
                    o51Var.i(l4b.Y0(false, ve6.a0(null, null, 2131746800, ve6.E(this.r1.a(), ',')), this.v1), z3, true);
                } else {
                    o51Var.i(ve6.M0(2131746801, null), z3, true);
                }
            } else {
                o51Var.i(ve6.M0(2131746802, null), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            ni0.h();
            sb.append(ni0.f("USD", 2, (long) (this.r1.c() * fg7.s1(this.a).l4.B3.i * 1.0E-5d * 100.0d), false));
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
        se0 se0Var;
        if (this.u1 && (se0Var = this.h1) != null && f >= se0Var.getX() && f <= se0Var.getX() + se0Var.getWidth() && f2 >= se0Var.getY() && f2 <= se0Var.getY() + se0Var.getHeight()) {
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
        gl.e3(new ac6(this, (byte) 28), 50L);
    }

    public final void y0() {
        boolean z;
        float f;
        boolean z2 = this.w1;
        se0 se0Var = this.h1;
        if (z2 && !this.I && se0Var != null && this.b.getY() > gl.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.u1 != z) {
            this.u1 = z;
            if (se0Var != null) {
                se0Var.setEnabled(z);
                se0Var.setClickable(z);
                ViewPropertyAnimator animate = se0Var.animate();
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
                yo8.s(scaleY, f3, 180L);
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
        o51 o51Var = this.n1;
        if (o51Var.e0 != z2) {
            o51Var.setEnabled(z2);
            o51Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = o51Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                yo8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            o51Var.setAlpha(f);
        }
    }
}
