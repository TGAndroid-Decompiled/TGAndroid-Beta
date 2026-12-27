package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jk7 extends d01 {
    public final ah0 k1;
    public final boolean l1;
    public final boolean m1;
    public final wa8 n1;
    public final EditTextBoldCursor o1;
    public final ad p1;
    public final z71 q1;
    public final ip r1;
    public final hl s1;
    public final hl t1;
    public hl u1;
    public long v1;
    public int w1;
    public boolean x1;
    public final hr2[] y1;
    public boolean z1;

    public jk7(android.content.Context r39, int r40, long r41, defpackage.kk7 r43, defpackage.rx1 r44, defpackage.krd r45, int r46, defpackage.qhe r47) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk7.<init>(android.content.Context, int, long, kk7, rx1, krd, int, qhe):void");
    }

    public static String B0(long j) {
        if (j <= 0) {
            return qo6.M0(2131746656, null);
        }
        String x = qo6.x(j, true);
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
        z71 z71Var = this.q1;
        if (z71Var.h0 != z2) {
            z71Var.setEnabled(z2);
            z71Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = z71Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                g19.t(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            z71Var.setAlpha(f);
        }
    }

    public final void C0(hl hlVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        hl hlVar2 = this.u1;
        int i2 = this.w1;
        this.w1 = 0;
        if (hlVar != null) {
            this.u1 = hlVar;
            i = 0;
        } else {
            hlVar = hl.j(0L, il.a);
            this.u1 = hlVar;
            i = this.w1 | 1;
            this.w1 = i;
        }
        if (this.t1.b < hlVar.b) {
            this.w1 = i | 4;
        }
        if (!hlVar.l() && this.s1.b > this.u1.b) {
            this.w1 |= 2;
        }
        if (!z2 && hlVar2.b == this.u1.b) {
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
            wa8 wa8Var = this.n1;
            if (this.w1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            wa8Var.a(f);
            wa8 wa8Var2 = this.n1;
            int i3 = this.w1;
            if ((i3 & 4) != 0) {
                wa8Var2.setText(qo6.a0(null, null, 2131743867, this.t1.g()));
            } else if ((i3 & 2) != 0) {
                wa8Var2.setText(qo6.a0(null, null, 2131743866, this.s1.g()));
            } else {
                wa8Var2.setText(qo6.M0(2131746641, null));
            }
        }
        if (z4 || z5) {
            z71 z71Var = this.q1;
            if (!this.m1) {
                if (!this.u1.l()) {
                    z71Var.i(wib.h1(false, qo6.a0(null, null, 2131746645, qo6.E(this.u1.a(), ',')), this.y1), z3, true);
                } else {
                    z71Var.i(qo6.M0(2131746646, null), z3, true);
                }
            } else {
                z71Var.i(qo6.M0(2131746647, null), z3, true);
            }
            A0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            vk0.h();
            sb.append(vk0.f("USD", 2, (long) (this.u1.c() * kq7.w1(this.a).r4.J3.i * 1.0E-5d * 100.0d), false));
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
        ah0 ah0Var;
        if (this.x1 && (ah0Var = this.k1) != null && f >= ah0Var.getX() && f <= ah0Var.getX() + ah0Var.getWidth() && f2 >= ah0Var.getY() && f2 <= ah0Var.getY() + ah0Var.getHeight()) {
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
    public final void j0() {
        this.z1 = true;
        z0();
    }

    @Override
    public final void show() {
        super.show();
        an.i3(new c57(this, (byte) 9), 50L);
    }

    public final void z0() {
        boolean z;
        float f;
        boolean z2 = this.z1;
        ah0 ah0Var = this.k1;
        if (z2 && !this.L && ah0Var != null && this.b.getY() > an.M(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.x1 != z) {
            this.x1 = z;
            if (ah0Var != null) {
                ah0Var.setEnabled(z);
                ah0Var.setClickable(z);
                ViewPropertyAnimator animate = ah0Var.animate();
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
                g19.t(scaleY, f3, 180L);
            }
        }
    }
}
