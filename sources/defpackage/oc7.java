package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class oc7 extends vy0 {
    public final qf0 h1;
    public final boolean i1;
    public final boolean j1;
    public final r18 k1;
    public final EditTextBoldCursor l1;
    public final gu0 m1;
    public final l61 n1;
    public final io o1;
    public final hk p1;
    public final hk q1;
    public hk r1;
    public long s1;
    public int t1;
    public boolean u1;
    public final wo2[] v1;
    public boolean w1;

    public oc7(android.content.Context r39, int r40, long r41, defpackage.pc7 r43, defpackage.hw1 r44, defpackage.ewb r45, int r46, defpackage.xkc r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oc7.<init>(android.content.Context, int, long, pc7, hw1, ewb, int, xkc):void");
    }

    public static String A0(long j) {
        if (j <= 0) {
            return jh6.M0(2131746750, null);
        }
        String x = jh6.x(j, true);
        if (!x.isEmpty()) {
            return Character.toUpperCase(x.charAt(0)) + x.substring(1);
        }
        return x;
    }

    public final void B0(hk hkVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        hk hkVar2 = this.r1;
        int i2 = this.t1;
        this.t1 = 0;
        if (hkVar != null) {
            this.r1 = hkVar;
            i = 0;
        } else {
            hkVar = hk.j(0L, ik.a);
            this.r1 = hkVar;
            i = this.t1 | 1;
            this.t1 = i;
        }
        if (this.q1.b < hkVar.b) {
            this.t1 = i | 4;
        }
        if (!hkVar.l() && this.p1.b > this.r1.b) {
            this.t1 |= 2;
        }
        if (!z2 && hkVar2.b == this.r1.b) {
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
            r18 r18Var = this.k1;
            if (this.t1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            r18Var.a(f);
            r18 r18Var2 = this.k1;
            int i3 = this.t1;
            if ((i3 & 4) != 0) {
                r18Var2.setText(jh6.a0(null, null, 2131743990, this.q1.g()));
            } else if ((i3 & 2) != 0) {
                r18Var2.setText(jh6.a0(null, null, 2131743989, this.p1.g()));
            } else {
                r18Var2.setText(jh6.M0(2131746735, null));
            }
        }
        if (z4 || z5) {
            l61 l61Var = this.n1;
            if (!this.j1) {
                if (!this.r1.l()) {
                    l61Var.i(t7b.a1(false, jh6.a0(null, null, 2131746739, jh6.E(this.r1.a(), ',')), this.v1), z3, true);
                } else {
                    l61Var.i(jh6.M0(2131746740, null), z3, true);
                }
            } else {
                l61Var.i(jh6.M0(2131746741, null), z3, true);
            }
            z0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            mj0.h();
            sb.append(mj0.f("USD", 2, (long) (this.r1.c() * li7.s1(this.a).n4.C3.i * 1.0E-5d * 100.0d), false));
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
        qf0 qf0Var;
        if (this.u1 && (qf0Var = this.h1) != null && f >= qf0Var.getX() && f <= qf0Var.getX() + qf0Var.getWidth() && f2 >= qf0Var.getY() && f2 <= qf0Var.getY() + qf0Var.getHeight()) {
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
        am.g3(new qa7(this, (byte) 2), 50L);
    }

    public final void y0() {
        boolean z;
        float f;
        boolean z2 = this.w1;
        qf0 qf0Var = this.h1;
        if (z2 && !this.I && qf0Var != null && this.b.getY() > am.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.u1 != z) {
            this.u1 = z;
            if (qf0Var != null) {
                qf0Var.setEnabled(z);
                qf0Var.setClickable(z);
                ViewPropertyAnimator animate = qf0Var.animate();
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
                zr8.s(scaleY, f3, 180L);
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
        l61 l61Var = this.n1;
        if (l61Var.e0 != z2) {
            l61Var.setEnabled(z2);
            l61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = l61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                zr8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            l61Var.setAlpha(f);
        }
    }
}
