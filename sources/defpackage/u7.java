package defpackage;

import android.view.ViewGroup;
public final class u7 extends xl4 {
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
                return tsa.a(((v7) viewGroup).getSpeed()) + "x  " + xd6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                l2a l2aVar = ((m2a) viewGroup).y;
                if (l2aVar == null) {
                    return null;
                }
                return l2aVar.getContentDescription();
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
                int i0 = ((m2a) this.f).y.i0();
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
                fc2 fc2Var = (fc2) viewGroup;
                vb2 vb2Var = fc2Var.D4;
                if (fc2Var.Q5.I3()) {
                    f = vb2Var.b;
                    i = vb2Var.f;
                    i2 = j2a.E;
                } else if (a77.Q4(fc2Var.Q5.k)) {
                    if (fc2Var.C4) {
                        p2a p2aVar = fc2Var.E4;
                        return p2aVar.a / p2aVar.g;
                    }
                    f = vb2Var.b;
                    i = vb2Var.f;
                    i2 = j2a.E;
                } else if (fc2Var.Q5.g4()) {
                    return fc2Var.Q5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((m2a) viewGroup).getProgress();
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
                fc2 fc2Var = (fc2) viewGroup;
                p2a p2aVar = fc2Var.E4;
                vb2 vb2Var = fc2Var.D4;
                if (fc2Var.Q5.I3()) {
                    vb2Var.g(f);
                } else if (a77.Q4(fc2Var.Q5.k)) {
                    if (fc2Var.C4) {
                        p2aVar.f(false, f);
                    } else {
                        vb2Var.g(f);
                    }
                } else if (fc2Var.Q5.g4()) {
                    if (fc2Var.C4) {
                        if (p2aVar != null) {
                            p2aVar.f(false, f);
                        }
                    } else if (vb2Var != null) {
                        vb2Var.g(f);
                    }
                    fc2Var.Q5.b0 = f;
                } else {
                    return;
                }
                fc2Var.g(f);
                fc2Var.invalidate();
                return;
            default:
                m2a m2aVar = (m2a) viewGroup;
                m2aVar.x = true;
                m2aVar.setProgress(f);
                m2aVar.f(true, f);
                m2aVar.x = false;
                return;
        }
    }

    public u7(m2a m2aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = m2aVar;
    }
}
