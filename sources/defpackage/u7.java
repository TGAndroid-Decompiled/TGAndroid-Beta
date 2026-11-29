package defpackage;

import android.view.ViewGroup;
public final class u7 extends am4 {
    public final byte e;
    public final ViewGroup f;

    public u7(ViewGroup viewGroup, byte b) {
        super(false);
        this.e = b;
        this.f = viewGroup;
    }

    @Override
    public final CharSequence d() {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return ura.a(((v7) viewGroup).getSpeed()) + "x  " + nd6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                m1a m1aVar = ((n1a) viewGroup).y;
                if (m1aVar == null) {
                    return null;
                }
                return m1aVar.getContentDescription();
        }
    }

    @Override
    public final float h() {
        switch (this.e) {
            case 0:
                return 0.2f;
            case 1:
            default:
                return super.h();
            case 2:
                int i0 = ((n1a) this.f).y.i0();
                if (i0 > 0) {
                    return 1.0f / i0;
                }
                return 0.05f;
        }
    }

    @Override
    public final float i() {
        switch (this.e) {
            case 0:
                return 3.0f;
            default:
                return super.i();
        }
    }

    @Override
    public final float j() {
        switch (this.e) {
            case 0:
                return 0.2f;
            default:
                return super.j();
        }
    }

    @Override
    public final float k() {
        float f;
        int i;
        int i2;
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                return ((v7) viewGroup).getSpeed();
            case 1:
                bd2 bd2Var = (bd2) viewGroup;
                rc2 rc2Var = bd2Var.D4;
                if (bd2Var.Q5.I3()) {
                    f = rc2Var.b;
                    i = rc2Var.f;
                    i2 = k1a.E;
                } else if (s67.Q4(bd2Var.Q5.k)) {
                    if (bd2Var.C4) {
                        q1a q1aVar = bd2Var.E4;
                        return q1aVar.a / q1aVar.g;
                    }
                    f = rc2Var.b;
                    i = rc2Var.f;
                    i2 = k1a.E;
                } else if (bd2Var.Q5.g4()) {
                    return bd2Var.Q5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((n1a) viewGroup).getProgress();
        }
    }

    @Override
    public final void l(float f) {
        byte b = this.e;
        ViewGroup viewGroup = this.f;
        switch (b) {
            case 0:
                ((v7) viewGroup).e(true, f);
                return;
            case 1:
                bd2 bd2Var = (bd2) viewGroup;
                q1a q1aVar = bd2Var.E4;
                rc2 rc2Var = bd2Var.D4;
                if (bd2Var.Q5.I3()) {
                    rc2Var.g(f);
                } else if (s67.Q4(bd2Var.Q5.k)) {
                    if (bd2Var.C4) {
                        q1aVar.f(false, f);
                    } else {
                        rc2Var.g(f);
                    }
                } else if (bd2Var.Q5.g4()) {
                    if (bd2Var.C4) {
                        if (q1aVar != null) {
                            q1aVar.f(false, f);
                        }
                    } else if (rc2Var != null) {
                        rc2Var.g(f);
                    }
                    bd2Var.Q5.b0 = f;
                } else {
                    return;
                }
                bd2Var.g(f);
                bd2Var.invalidate();
                return;
            default:
                n1a n1aVar = (n1a) viewGroup;
                n1aVar.x = true;
                n1aVar.setProgress(f);
                n1aVar.f(true, f);
                n1aVar.x = false;
                return;
        }
    }

    public u7(n1a n1aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = n1aVar;
    }
}
