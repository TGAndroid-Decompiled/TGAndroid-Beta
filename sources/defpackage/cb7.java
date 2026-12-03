package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class cb7 extends ky0 {
    public final ff0 h1;
    public final boolean i1;
    public final boolean j1;
    public final hz7 k1;
    public final EditTextBoldCursor l1;
    public final vt0 m1;
    public final a61 n1;
    public final un o1;
    public final vj p1;
    public final vj q1;
    public vj r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final mo2[] v1;
    public boolean w1;

    public cb7(android.content.Context r38, int r39, long r40, defpackage.db7 r42, defpackage.bw1 r43, defpackage.rtb r44, int r45, defpackage.pic r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb7.<init>(android.content.Context, int, long, db7, bw1, rtb, int, pic):void");
    }

    public static String A0(long j) {
        if (j <= 0) {
            return of6.M0(2131746806, null);
        }
        String x = of6.x(j, true);
        if (!x.isEmpty()) {
            return Character.toUpperCase(x.charAt(0)) + x.substring(1);
        }
        return x;
    }

    public final void B0(vj vjVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        vj vjVar2 = this.r1;
        int i2 = this.t1;
        this.t1 = 0;
        if (vjVar != null) {
            this.r1 = vjVar;
            i = 0;
        } else {
            vjVar = vj.j(0L, wj.a);
            this.r1 = vjVar;
            i = this.t1 | 1;
            this.t1 = i;
        }
        if (this.q1.b < vjVar.b) {
            this.t1 = i | 4;
        }
        if (!vjVar.l() && this.p1.b > this.r1.b) {
            this.t1 |= 2;
        }
        if (!z2 && vjVar2.b == this.r1.b) {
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
            hz7 hz7Var = this.k1;
            if (this.t1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            hz7Var.a(f);
            hz7 hz7Var2 = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                hz7Var2.setText(of6.a0(null, null, 2131744057, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                hz7Var2.setText(of6.a0(null, null, 2131744056, this.p1.g()));
            } else {
                hz7Var2.setText(of6.M0(2131746791, null));
            }
        }
        if (z4 || z5) {
            a61 a61Var = this.n1;
            if (!this.j1) {
                if (!this.r1.l()) {
                    a61Var.i(e5b.Z0(false, of6.a0(null, null, 2131746795, of6.E(this.r1.a(), ',')), this.v1), z3, true);
                } else {
                    a61Var.i(of6.M0(2131746796, null), z3, true);
                }
            } else {
                a61Var.i(of6.M0(2131746797, null), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            aj0.h();
            sb.append(aj0.f("USD", 2, (long) (this.r1.c() * yg7.s1(this.a).l4.C3.i * 1.0E-5d * 100.0d), false));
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
        ff0 ff0Var;
        if (this.u1 && (ff0Var = this.h1) != null && f >= ff0Var.getX() && f <= ff0Var.getX() + ff0Var.getWidth() && f2 >= ff0Var.getY() && f2 <= ff0Var.getY() + ff0Var.getHeight()) {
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
        ol.e3(new pc6(this, (byte) 29), 50L);
    }

    public final void y0() {
        boolean z;
        float f;
        boolean z2 = this.w1;
        ff0 ff0Var = this.h1;
        if (z2 && !this.I && ff0Var != null && this.b.getY() > ol.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.u1 != z) {
            this.u1 = z;
            if (ff0Var != null) {
                ff0Var.setEnabled(z);
                ff0Var.setClickable(z);
                ViewPropertyAnimator animate = ff0Var.animate();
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
                np8.s(scaleY, f3, 180L);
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
        a61 a61Var = this.n1;
        if (a61Var.e0 != z2) {
            a61Var.setEnabled(z2);
            a61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = a61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                np8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            a61Var.setAlpha(f);
        }
    }
}
