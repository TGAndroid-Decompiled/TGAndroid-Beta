package defpackage;

import android.view.ViewGroup;
public final class u7 extends nn4 {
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
                return qua.a(((v7) viewGroup).getSpeed()) + "x  " + of6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                d4a d4aVar = ((e4a) viewGroup).y;
                if (d4aVar == null) {
                    return null;
                }
                return d4aVar.getContentDescription();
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
                int i0 = ((e4a) this.f).y.i0();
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
                ld2 ld2Var = (ld2) viewGroup;
                ad2 ad2Var = ld2Var.G4;
                if (ld2Var.T5.I3()) {
                    f = ad2Var.b;
                    i = ad2Var.f;
                    i2 = b4a.E;
                } else if (s87.Q4(ld2Var.T5.k)) {
                    if (ld2Var.F4) {
                        h4a h4aVar = ld2Var.H4;
                        return h4aVar.a / h4aVar.g;
                    }
                    f = ad2Var.b;
                    i = ad2Var.f;
                    i2 = b4a.E;
                } else if (ld2Var.T5.g4()) {
                    return ld2Var.T5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((e4a) viewGroup).getProgress();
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
                ld2 ld2Var = (ld2) viewGroup;
                h4a h4aVar = ld2Var.H4;
                ad2 ad2Var = ld2Var.G4;
                if (ld2Var.T5.I3()) {
                    ad2Var.g(f);
                } else if (s87.Q4(ld2Var.T5.k)) {
                    if (ld2Var.F4) {
                        h4aVar.f(false, f);
                    } else {
                        ad2Var.g(f);
                    }
                } else if (ld2Var.T5.g4()) {
                    if (ld2Var.F4) {
                        if (h4aVar != null) {
                            h4aVar.f(false, f);
                        }
                    } else if (ad2Var != null) {
                        ad2Var.g(f);
                    }
                    ld2Var.T5.b0 = f;
                } else {
                    return;
                }
                ld2Var.g(f);
                ld2Var.invalidate();
                return;
            default:
                e4a e4aVar = (e4a) viewGroup;
                e4aVar.x = true;
                e4aVar.setProgress(f);
                e4aVar.f(true, f);
                e4aVar.x = false;
                return;
        }
    }

    public u7(e4a e4aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = e4aVar;
    }
}
