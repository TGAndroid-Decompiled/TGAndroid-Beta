package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class me7 extends dz0 {
    public final hg0 k1;
    public final boolean l1;
    public final boolean m1;
    public final w48 n1;
    public final EditTextBoldCursor o1;
    public final wc p1;
    public final w61 q1;
    public final vo r1;
    public final uk s1;
    public final uk t1;
    public uk u1;
    public long v1;
    public int w1;
    public boolean x1;
    public final to2[] y1;
    public boolean z1;

    public me7(android.content.Context r39, int r40, long r41, defpackage.ne7 r43, defpackage.yv1 r44, defpackage.ule r45, int r46, defpackage.ubf r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me7.<init>(android.content.Context, int, long, ne7, yv1, ule, int, ubf):void");
    }

    public static String B0(long j) {
        if (j <= 0) {
            return fj6.M0(2131746623, null);
        }
        String x = fj6.x(j, true);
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
        w61 w61Var = this.q1;
        if (w61Var.h0 != z2) {
            w61Var.setEnabled(z2);
            w61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = w61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                nu8.t(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            w61Var.setAlpha(f);
        }
    }

    public final void C0(uk ukVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        uk ukVar2 = this.u1;
        int i2 = this.w1;
        this.w1 = 0;
        if (ukVar != null) {
            this.u1 = ukVar;
            i = 0;
        } else {
            ukVar = uk.j(0L, vk.a);
            this.u1 = ukVar;
            i = this.w1 | 1;
            this.w1 = i;
        }
        if (this.t1.b < ukVar.b) {
            this.w1 = i | 4;
        }
        if (!ukVar.l() && this.s1.b > this.u1.b) {
            this.w1 |= 2;
        }
        if (!z2 && ukVar2.b == this.u1.b) {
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
            w48 w48Var = this.n1;
            if (this.w1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            w48Var.a(f);
            w48 w48Var2 = this.n1;
            int i3 = this.w1;
            if ((i3 & 4) != 0) {
                w48Var2.setText(fj6.a0(null, null, 2131743833, this.t1.g()));
            } else if ((i3 & 2) != 0) {
                w48Var2.setText(fj6.a0(null, null, 2131743832, this.s1.g()));
            } else {
                w48Var2.setText(fj6.M0(2131746608, null));
            }
        }
        if (z4 || z5) {
            w61 w61Var = this.q1;
            if (!this.m1) {
                if (!this.u1.l()) {
                    w61Var.i(l9b.h1(false, fj6.a0(null, null, 2131746612, fj6.E(this.u1.a(), ',')), this.y1), z3, true);
                } else {
                    w61Var.i(fj6.M0(2131746613, null), z3, true);
                }
            } else {
                w61Var.i(fj6.M0(2131746614, null), z3, true);
            }
            A0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            ck0.h();
            sb.append(ck0.f("USD", 2, (long) (this.u1.c() * mk7.w1(this.a).r4.K3.i * 1.0E-5d * 100.0d), false));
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
        hg0 hg0Var;
        if (this.x1 && (hg0Var = this.k1) != null && f >= hg0Var.getX() && f <= hg0Var.getX() + hg0Var.getWidth() && f2 >= hg0Var.getY() && f2 <= hg0Var.getY() + hg0Var.getHeight()) {
            return false;
        }
        return super.Q(f, f2);
    }

    @Override
    public final void b0(float f) {
        super.b0(f);
        z0();
    }

    @Override
    public final void j0() {
        this.z1 = true;
        z0();
    }

    @Override
    public final void show() {
        super.show();
        nm.i3(new yv6(this, (byte) 13), 50L);
    }

    public final void z0() {
        boolean z;
        float f;
        boolean z2 = this.z1;
        hg0 hg0Var = this.k1;
        if (z2 && !this.L && hg0Var != null && this.b.getY() > nm.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.x1 != z) {
            this.x1 = z;
            if (hg0Var != null) {
                hg0Var.setEnabled(z);
                hg0Var.setClickable(z);
                ViewPropertyAnimator animate = hg0Var.animate();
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
                nu8.t(scaleY, f3, 180L);
            }
        }
    }
}
