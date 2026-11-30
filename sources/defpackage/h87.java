package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class h87 extends nx0 {
    public boolean A1;
    public final ie0 l1;
    public final boolean m1;
    public final boolean n1;
    public final hw7 o1;
    public final EditTextBoldCursor p1;
    public final xs0 q1;
    public final d51 r1;
    public final hn s1;
    public final nj t1;
    public final nj u1;
    public nj v1;
    public long w1;
    public int x1;
    public boolean y1;
    public final fn2[] z1;

    public h87(android.content.Context r38, int r39, long r40, defpackage.i87 r42, defpackage.cv1 r43, defpackage.kqb r44, int r45, defpackage.gfc r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h87.<init>(android.content.Context, int, long, i87, cv1, kqb, int, gfc):void");
    }

    public static String G0(long j) {
        if (j <= 0) {
            return sc6.M0(2131746811, null);
        }
        String x = sc6.x(j, true);
        if (!x.isEmpty()) {
            return Character.toUpperCase(x.charAt(0)) + x.substring(1);
        }
        return x;
    }

    public final void E0() {
        boolean z;
        float f;
        boolean z2 = this.A1;
        ie0 ie0Var = this.l1;
        if (z2 && !this.J && ie0Var != null && this.b.getY() > gl.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.y1 != z) {
            this.y1 = z;
            if (ie0Var != null) {
                ie0Var.setEnabled(z);
                ie0Var.setClickable(z);
                ViewPropertyAnimator animate = ie0Var.animate();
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
                km8.s(scaleY, f3, 180L);
            }
        }
    }

    public final void F0(boolean z) {
        boolean z2;
        if (this.x1 == 0 && (this.v1.b >= 0 || this.w1 > 0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        d51 d51Var = this.r1;
        if (d51Var.e0 != z2) {
            d51Var.setEnabled(z2);
            d51Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = d51Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                km8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            d51Var.setAlpha(f);
        }
    }

    public final void H0(nj njVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        nj njVar2 = this.v1;
        int i2 = this.x1;
        this.x1 = 0;
        if (njVar != null) {
            this.v1 = njVar;
            i = 0;
        } else {
            njVar = nj.j(0L, oj.a);
            this.v1 = njVar;
            i = this.x1 | 1;
            this.x1 = i;
        }
        if (this.u1.b < njVar.b) {
            this.x1 = i | 4;
        }
        if (!njVar.l() && this.t1.b > this.v1.b) {
            this.x1 |= 2;
        }
        if (!z2 && njVar2.b == this.v1.b) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z2 && i2 == this.x1) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            hw7 hw7Var = this.o1;
            if (this.x1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            hw7Var.a(f);
            hw7 hw7Var2 = this.o1;
            int i3 = this.x1;
            if ((i3 & 4) != 0) {
                hw7Var2.setText(sc6.a0(null, null, 2131744063, this.u1.g()));
            } else if ((i3 & 2) != 0) {
                hw7Var2.setText(sc6.a0(null, null, 2131744062, this.t1.g()));
            } else {
                hw7Var2.setText(sc6.M0(2131746796, null));
            }
        }
        if (z4 || z5) {
            d51 d51Var = this.r1;
            if (!this.n1) {
                if (!this.v1.l()) {
                    d51Var.i(b2b.Y0(false, sc6.a0(null, null, 2131746800, sc6.E(this.v1.a(), ',')), this.z1), z3, true);
                } else {
                    d51Var.i(sc6.M0(2131746801, null), z3, true);
                }
            } else {
                d51Var.i(sc6.M0(2131746802, null), z3, true);
            }
            F0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            di0.h();
            sb.append(di0.f("USD", 2, (long) (this.v1.c() * ce7.s1(this.a).l4.A3.i * 1.0E-5d * 100.0d), false));
            this.s1.c(sb, z3, true);
        }
        if (z && z4) {
            String b = this.v1.b();
            this.p1.setText(b);
            this.p1.setSelection(b.length());
        }
    }

    @Override
    public final boolean U(float f, float f2) {
        ie0 ie0Var;
        if (this.y1 && (ie0Var = this.l1) != null && f >= ie0Var.getX() && f <= ie0Var.getX() + ie0Var.getWidth() && f2 >= ie0Var.getY() && f2 <= ie0Var.getY() + ie0Var.getHeight()) {
            return false;
        }
        return super.U(f, f2);
    }

    @Override
    public final void d0(float f) {
        super.d0(f);
        E0();
    }

    @Override
    public final void show() {
        super.show();
        gl.e3(new gb6(this, (byte) 26), 50L);
    }

    @Override
    public final void x() {
        this.A1 = true;
        E0();
    }
}
