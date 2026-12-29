package defpackage;

import android.view.ViewGroup;
public final class u7 extends op4 {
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
                return vya.a(((v7) viewGroup).getSpeed()) + "x  " + fj6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                v8a v8aVar = ((w8a) viewGroup).y;
                if (v8aVar == null) {
                    return null;
                }
                return v8aVar.getContentDescription();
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
                int f0 = ((w8a) this.f).y.f0();
                if (f0 > 0) {
                    return 1.0f / f0;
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
                pd2 pd2Var = (pd2) viewGroup;
                ed2 ed2Var = pd2Var.J4;
                if (pd2Var.W5.W3()) {
                    f = ed2Var.b;
                    i = ed2Var.f;
                    i2 = s8a.E;
                } else if (dc7.f5(pd2Var.W5.k)) {
                    if (pd2Var.I4) {
                        z8a z8aVar = pd2Var.K4;
                        return z8aVar.a / z8aVar.g;
                    }
                    f = ed2Var.b;
                    i = ed2Var.f;
                    i2 = s8a.E;
                } else if (pd2Var.W5.u4()) {
                    return pd2Var.W5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((w8a) viewGroup).getProgress();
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
                pd2 pd2Var = (pd2) viewGroup;
                z8a z8aVar = pd2Var.K4;
                ed2 ed2Var = pd2Var.J4;
                if (pd2Var.W5.W3()) {
                    ed2Var.g(f);
                } else if (dc7.f5(pd2Var.W5.k)) {
                    if (pd2Var.I4) {
                        z8aVar.g(false, f);
                    } else {
                        ed2Var.g(f);
                    }
                } else if (pd2Var.W5.u4()) {
                    if (pd2Var.I4) {
                        if (z8aVar != null) {
                            z8aVar.g(false, f);
                        }
                    } else if (ed2Var != null) {
                        ed2Var.g(f);
                    }
                    pd2Var.W5.b0 = f;
                } else {
                    return;
                }
                pd2Var.g(f);
                pd2Var.invalidate();
                return;
            default:
                w8a w8aVar = (w8a) viewGroup;
                w8aVar.x = true;
                w8aVar.setProgress(f);
                w8aVar.f(true, f);
                w8aVar.x = false;
                return;
        }
    }

    public u7(w8a w8aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = w8aVar;
    }
}
