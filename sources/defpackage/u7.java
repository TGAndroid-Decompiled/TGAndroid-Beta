package defpackage;

import android.view.ViewGroup;
public final class u7 extends pn4 {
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
                return rua.a(((v7) viewGroup).getSpeed()) + "x  " + qf6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                e4a e4aVar = ((f4a) viewGroup).y;
                if (e4aVar == null) {
                    return null;
                }
                return e4aVar.getContentDescription();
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
                int i0 = ((f4a) this.f).y.i0();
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
                md2 md2Var = (md2) viewGroup;
                bd2 bd2Var = md2Var.G4;
                if (md2Var.T5.J3()) {
                    f = bd2Var.b;
                    i = bd2Var.f;
                    i2 = c4a.E;
                } else if (u87.R4(md2Var.T5.k)) {
                    if (md2Var.F4) {
                        i4a i4aVar = md2Var.H4;
                        return i4aVar.a / i4aVar.g;
                    }
                    f = bd2Var.b;
                    i = bd2Var.f;
                    i2 = c4a.E;
                } else if (md2Var.T5.h4()) {
                    return md2Var.T5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((f4a) viewGroup).getProgress();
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
                md2 md2Var = (md2) viewGroup;
                i4a i4aVar = md2Var.H4;
                bd2 bd2Var = md2Var.G4;
                if (md2Var.T5.J3()) {
                    bd2Var.g(f);
                } else if (u87.R4(md2Var.T5.k)) {
                    if (md2Var.F4) {
                        i4aVar.f(false, f);
                    } else {
                        bd2Var.g(f);
                    }
                } else if (md2Var.T5.h4()) {
                    if (md2Var.F4) {
                        if (i4aVar != null) {
                            i4aVar.f(false, f);
                        }
                    } else if (bd2Var != null) {
                        bd2Var.g(f);
                    }
                    md2Var.T5.b0 = f;
                } else {
                    return;
                }
                md2Var.g(f);
                md2Var.invalidate();
                return;
            default:
                f4a f4aVar = (f4a) viewGroup;
                f4aVar.x = true;
                f4aVar.setProgress(f);
                f4aVar.f(true, f);
                f4aVar.x = false;
                return;
        }
    }

    public u7(f4a f4aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = f4aVar;
    }
}
