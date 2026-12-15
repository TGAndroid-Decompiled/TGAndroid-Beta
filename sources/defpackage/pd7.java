package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pd7 extends vy0 {
    public final rf0 h1;
    public final boolean i1;
    public final boolean j1;
    public final y28 k1;
    public final EditTextBoldCursor l1;
    public final gu0 m1;
    public final o61 n1;
    public final jo o1;
    public final ik p1;
    public final ik q1;
    public ik r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final ip2[] v1;
    public boolean w1;

    public pd7(android.content.Context r39, int r40, long r41, defpackage.qd7 r43, defpackage.gw1 r44, defpackage.ayb r45, int r46, defpackage.zmc r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd7.<init>(android.content.Context, int, long, qd7, gw1, ayb, int, zmc):void");
    }

    public static String A0(long j) {
        if (j <= 0) {
            return ii6.M0(2131746734, null);
        }
        String x = ii6.x(j, true);
        if (!x.isEmpty()) {
            return Character.toUpperCase(x.charAt(0)) + x.substring(1);
        }
        return x;
    }

    public final void B0(ik ikVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        ik ikVar2 = this.r1;
        int i2 = this.t1;
        this.t1 = 0;
        if (ikVar != null) {
            this.r1 = ikVar;
            i = 0;
        } else {
            ikVar = ik.j(0L, jk.a);
            this.r1 = ikVar;
            i = this.t1 | 1;
            this.t1 = i;
        }
        if (this.q1.b < ikVar.b) {
            this.t1 = i | 4;
        }
        if (!ikVar.l() && this.p1.b > this.r1.b) {
            this.t1 |= 2;
        }
        if (!z2 && ikVar2.b == this.r1.b) {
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
            y28 y28Var = this.k1;
            if (this.t1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            y28Var.a(f);
            y28 y28Var2 = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                y28Var2.setText(ii6.a0(null, null, 2131743974, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                y28Var2.setText(ii6.a0(null, null, 2131743973, this.p1.g()));
            } else {
                y28Var2.setText(ii6.M0(2131746719, null));
            }
        }
        if (z4 || z5) {
            o61 o61Var = this.n1;
            if (!this.j1) {
                if (!this.r1.l()) {
                    o61Var.i(k9b.a1(false, ii6.a0(null, null, 2131746723, ii6.E(this.r1.a(), ',')), this.v1), z3, true);
                } else {
                    o61Var.i(ii6.M0(2131746724, null), z3, true);
                }
            } else {
                o61Var.i(ii6.M0(2131746725, null), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (this.r1.c() * mj7.s1(this.a).n4.B3.i * 1.0E-5d * 100.0d), false));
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
        rf0 rf0Var;
        if (this.u1 && (rf0Var = this.h1) != null && f >= rf0Var.getX() && f <= rf0Var.getX() + rf0Var.getWidth() && f2 >= rf0Var.getY() && f2 <= rf0Var.getY() + rf0Var.getHeight()) {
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
        bm.g3(new da7(this, (byte) 3), 50L);
    }

    public final void y0() {
        boolean z;
        float f;
        boolean z2 = this.w1;
        rf0 rf0Var = this.h1;
        if (z2 && !this.I && rf0Var != null && this.b.getY() > bm.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.u1 != z) {
            this.u1 = z;
            if (rf0Var != null) {
                rf0Var.setEnabled(z);
                rf0Var.setClickable(z);
                ViewPropertyAnimator animate = rf0Var.animate();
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
                dt8.t(scaleY, f3, 180L);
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
        o61 o61Var = this.n1;
        if (o61Var.e0 != z2) {
            o61Var.setEnabled(z2);
            o61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = o61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                dt8.t(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            o61Var.setAlpha(f);
        }
    }
}
