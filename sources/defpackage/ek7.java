package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ek7 extends h01 {
    public final dh0 k1;
    public final boolean l1;
    public final boolean m1;
    public final da8 n1;
    public final EditTextBoldCursor o1;
    public final ad p1;
    public final d81 q1;
    public final kp r1;
    public final jl s1;
    public final jl t1;
    public jl u1;
    public long v1;
    public int w1;
    public boolean x1;
    public final nr2[] y1;
    public boolean z1;

    public ek7(android.content.Context r39, int r40, long r41, defpackage.fk7 r43, defpackage.wx1 r44, defpackage.z6c r45, int r46, defpackage.cxc r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek7.<init>(android.content.Context, int, long, fk7, wx1, z6c, int, cxc):void");
    }

    public static String B0(long j) {
        if (j <= 0) {
            return uo6.M0(2131746656, null);
        }
        String x = uo6.x(j, true);
        if (!x.isEmpty()) {
            return Character.toUpperCase(x.charAt(0)) + x.substring(1);
        }
        return x;
    }

    public final void A0(boolean z) {
        boolean z2;
        if (this.w1 == 0 && (this.u1.b >= 0 || this.v1 > 0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        d81 d81Var = this.q1;
        if (d81Var.h0 != z2) {
            d81Var.setEnabled(z2);
            d81Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = d81Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                k09.t(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            d81Var.setAlpha(f);
        }
    }

    public final void C0(jl jlVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        jl jlVar2 = this.u1;
        int i2 = this.w1;
        this.w1 = 0;
        if (jlVar != null) {
            this.u1 = jlVar;
            i = 0;
        } else {
            jlVar = jl.j(0L, kl.a);
            this.u1 = jlVar;
            i = this.w1 | 1;
            this.w1 = i;
        }
        if (this.t1.b < jlVar.b) {
            this.w1 = i | 4;
        }
        if (!jlVar.l() && this.s1.b > this.u1.b) {
            this.w1 |= 2;
        }
        if (!z2 && jlVar2.b == this.u1.b) {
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
            da8 da8Var = this.n1;
            if (this.w1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            da8Var.a(f);
            da8 da8Var2 = this.n1;
            int i3 = this.w1;
            if ((i3 & 4) != 0) {
                da8Var2.setText(uo6.a0(null, null, 2131743867, this.t1.g()));
            } else if ((i3 & 2) != 0) {
                da8Var2.setText(uo6.a0(null, null, 2131743866, this.s1.g()));
            } else {
                da8Var2.setText(uo6.M0(2131746641, null));
            }
        }
        if (z4 || z5) {
            d81 d81Var = this.q1;
            if (!this.m1) {
                if (!this.u1.l()) {
                    d81Var.i(eib.h1(false, uo6.a0(null, null, 2131746645, uo6.E(this.u1.a(), ',')), this.y1), z3, true);
                } else {
                    d81Var.i(uo6.M0(2131746646, null), z3, true);
                }
            } else {
                d81Var.i(uo6.M0(2131746647, null), z3, true);
            }
            A0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            yk0.h();
            sb.append(yk0.f("USD", 2, (long) (this.u1.c() * cq7.w1(this.a).r4.H3.i * 1.0E-5d * 100.0d), false));
            this.r1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.u1.b();
            this.o1.setText(b);
            this.o1.setSelection(b.length());
        }
    }

    @Override
    public final boolean Q(float f, float f2) {
        dh0 dh0Var;
        if (this.x1 && (dh0Var = this.k1) != null && f >= dh0Var.getX() && f <= dh0Var.getX() + dh0Var.getWidth() && f2 >= dh0Var.getY() && f2 <= dh0Var.getY() + dh0Var.getHeight()) {
            return false;
        }
        return super.Q(f, f2);
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        z0();
    }

    @Override
    public final void i0() {
        this.z1 = true;
        z0();
    }

    @Override
    public final void show() {
        super.show();
        cn.h3(new r17(this, (byte) 11), 50L);
    }

    public final void z0() {
        boolean z;
        float f;
        boolean z2 = this.z1;
        dh0 dh0Var = this.k1;
        if (z2 && !this.L && dh0Var != null && this.b.getY() > cn.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.x1 != z) {
            this.x1 = z;
            if (dh0Var != null) {
                dh0Var.setEnabled(z);
                dh0Var.setClickable(z);
                ViewPropertyAnimator animate = dh0Var.animate();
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
                k09.t(scaleY, f3, 180L);
            }
        }
    }
}
