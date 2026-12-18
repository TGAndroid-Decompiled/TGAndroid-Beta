package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hj7 extends jz0 {
    public final cg0 k1;
    public final boolean l1;
    public final boolean m1;
    public final l98 n1;
    public final EditTextBoldCursor o1;
    public final uu0 p1;
    public final f71 q1;
    public final ko r1;
    public final jk s1;
    public final jk t1;
    public jk u1;
    public long v1;
    public int w1;
    public boolean x1;
    public final mq2[] y1;
    public boolean z1;

    public hj7(android.content.Context r39, int r40, long r41, defpackage.ij7 r43, defpackage.zw1 r44, defpackage.f6c r45, int r46, defpackage.yvc r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj7.<init>(android.content.Context, int, long, ij7, zw1, f6c, int, yvc):void");
    }

    public static String A0(long j) {
        if (j <= 0) {
            return on6.M0(2131746698, null);
        }
        String x = on6.x(j, true);
        if (!x.isEmpty()) {
            return Character.toUpperCase(x.charAt(0)) + x.substring(1);
        }
        return x;
    }

    public final void B0(jk jkVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        jk jkVar2 = this.u1;
        int i2 = this.w1;
        this.w1 = 0;
        if (jkVar != null) {
            this.u1 = jkVar;
            i = 0;
        } else {
            jkVar = jk.j(0L, kk.a);
            this.u1 = jkVar;
            i = this.w1 | 1;
            this.w1 = i;
        }
        if (this.t1.b < jkVar.b) {
            this.w1 = i | 4;
        }
        if (!jkVar.l() && this.s1.b > this.u1.b) {
            this.w1 |= 2;
        }
        if (!z2 && jkVar2.b == this.u1.b) {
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
            l98 l98Var = this.n1;
            if (this.w1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            l98Var.a(f);
            l98 l98Var2 = this.n1;
            int i3 = this.w1;
            if ((i3 & 4) != 0) {
                l98Var2.setText(on6.a0(null, null, 2131743938, this.t1.g()));
            } else if ((i3 & 2) != 0) {
                l98Var2.setText(on6.a0(null, null, 2131743937, this.s1.g()));
            } else {
                l98Var2.setText(on6.M0(2131746683, null));
            }
        }
        if (z4 || z5) {
            f71 f71Var = this.q1;
            if (!this.m1) {
                if (!this.u1.l()) {
                    f71Var.i(fhb.h1(false, on6.a0(null, null, 2131746687, on6.E(this.u1.a(), ',')), this.y1), z3, true);
                } else {
                    f71Var.i(on6.M0(2131746688, null), z3, true);
                }
            } else {
                f71Var.i(on6.M0(2131746689, null), z3, true);
            }
            y0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            yj0.h();
            sb.append(yj0.f("USD", 2, (long) (this.u1.c() * ep7.s1(this.a).q4.C3.i * 1.0E-5d * 100.0d), false));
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
        cg0 cg0Var;
        if (this.x1 && (cg0Var = this.k1) != null && f >= cg0Var.getX() && f <= cg0Var.getX() + cg0Var.getWidth() && f2 >= cg0Var.getY() && f2 <= cg0Var.getY() + cg0Var.getHeight()) {
            return false;
        }
        return super.P(f, f2);
    }

    @Override
    public final void Z(float f) {
        super.Z(f);
        x0();
    }

    @Override
    public final void h0() {
        this.z1 = true;
        x0();
    }

    @Override
    public final void show() {
        super.show();
        cm.g3(new vf7(this, (byte) 3), 50L);
    }

    public final void x0() {
        boolean z;
        float f;
        boolean z2 = this.z1;
        cg0 cg0Var = this.k1;
        if (z2 && !this.L && cg0Var != null && this.b.getY() > cm.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.x1 != z) {
            this.x1 = z;
            if (cg0Var != null) {
                cg0Var.setEnabled(z);
                cg0Var.setClickable(z);
                ViewPropertyAnimator animate = cg0Var.animate();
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
                wz8.t(scaleY, f3, 180L);
            }
        }
    }

    public final void y0(boolean z) {
        boolean z2;
        if (this.w1 == 0 && (this.u1.b >= 0 || this.v1 > 0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        f71 f71Var = this.q1;
        if (f71Var.h0 != z2) {
            f71Var.setEnabled(z2);
            f71Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = f71Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                wz8.t(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            f71Var.setAlpha(f);
        }
    }
}
