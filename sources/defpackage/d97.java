package defpackage;

import android.view.ViewPropertyAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class d97 extends my0 {
    public boolean A1;
    public final if0 l1;
    public final boolean m1;
    public final boolean n1;
    public final qw7 o1;
    public final EditTextBoldCursor p1;
    public final wc q1;
    public final c61 r1;
    public final jo s1;
    public final ok t1;
    public final ok u1;
    public ok v1;
    public long w1;
    public int x1;
    public boolean y1;
    public final do2[] z1;

    public d97(android.content.Context r38, int r39, long r40, defpackage.e97 r42, defpackage.zv1 r43, defpackage.wqb r44, int r45, defpackage.rfc r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d97.<init>(android.content.Context, int, long, e97, zv1, wqb, int, rfc):void");
    }

    public static String G0(long j) {
        if (j <= 0) {
            return nd6.M0(2131746787, null);
        }
        String x = nd6.x(j, true);
        if (!x.isEmpty()) {
            return Character.toUpperCase(x.charAt(0)) + x.substring(1);
        }
        return x;
    }

    public final void E0() {
        boolean z;
        float f;
        boolean z2 = this.A1;
        if0 if0Var = this.l1;
        if (z2 && !this.J && if0Var != null && this.b.getY() > hm.L(32.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (this.y1 != z) {
            this.y1 = z;
            if (if0Var != null) {
                if0Var.setEnabled(z);
                if0Var.setClickable(z);
                ViewPropertyAnimator animate = if0Var.animate();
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
                um8.s(scaleY, f3, 180L);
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
        c61 c61Var = this.r1;
        if (c61Var.e0 != z2) {
            c61Var.setEnabled(z2);
            c61Var.setClickable(z2);
            float f = 0.6f;
            if (z) {
                ViewPropertyAnimator animate = c61Var.animate();
                if (z2) {
                    f = 1.0f;
                }
                um8.s(animate, f, 180L);
                return;
            }
            if (z2) {
                f = 1.0f;
            }
            c61Var.setAlpha(f);
        }
    }

    public final void H0(ok okVar, boolean z, boolean z2, boolean z3) {
        int i;
        boolean z4;
        boolean z5;
        float f;
        ok okVar2 = this.v1;
        int i2 = this.x1;
        this.x1 = 0;
        if (okVar != null) {
            this.v1 = okVar;
            i = 0;
        } else {
            okVar = ok.j(0L, pk.a);
            this.v1 = okVar;
            i = this.x1 | 1;
            this.x1 = i;
        }
        if (this.u1.b < okVar.b) {
            this.x1 = i | 4;
        }
        if (!okVar.l() && this.t1.b > this.v1.b) {
            this.x1 |= 2;
        }
        if (!z2 && okVar2.b == this.v1.b) {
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
            qw7 qw7Var = this.o1;
            if (this.x1 == 0) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            qw7Var.a(f);
            qw7 qw7Var2 = this.o1;
            int i3 = this.x1;
            if ((i3 & 4) != 0) {
                qw7Var2.setText(nd6.a0(null, null, 2131744039, this.u1.g()));
            } else if ((i3 & 2) != 0) {
                qw7Var2.setText(nd6.a0(null, null, 2131744038, this.t1.g()));
            } else {
                qw7Var2.setText(nd6.M0(2131746772, null));
            }
        }
        if (z4 || z5) {
            c61 c61Var = this.r1;
            if (!this.n1) {
                if (!this.v1.l()) {
                    c61Var.i(h2b.Z0(false, nd6.a0(null, null, 2131746776, nd6.E(this.v1.a(), ',')), this.z1), z3, true);
                } else {
                    c61Var.i(nd6.M0(2131746777, null), z3, true);
                }
            } else {
                c61Var.i(nd6.M0(2131746778, null), z3, true);
            }
            F0(z3);
        }
        if (z4) {
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            dj0.h();
            sb.append(dj0.f("USD", 2, (long) (this.v1.c() * ye7.t1(this.a).m4.A3.i * 1.0E-5d * 100.0d), false));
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
        if0 if0Var;
        if (this.y1 && (if0Var = this.l1) != null && f >= if0Var.getX() && f <= if0Var.getX() + if0Var.getWidth() && f2 >= if0Var.getY() && f2 <= if0Var.getY() + if0Var.getHeight()) {
            return false;
        }
        return super.U(f, f2);
    }

    @Override
    public final void e0(float f) {
        super.e0(f);
        E0();
    }

    @Override
    public final void show() {
        super.show();
        hm.d3(new c97(this, (byte) 0), 50L);
    }

    @Override
    public final void w() {
        this.A1 = true;
        E0();
    }
}
