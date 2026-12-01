package defpackage;

import android.view.ViewGroup;
public final class u7 extends um4 {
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
                return yta.a(((v7) viewGroup).getSpeed()) + "x  " + ue6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                o3a o3aVar = ((p3a) viewGroup).y;
                if (o3aVar == null) {
                    return null;
                }
                return o3aVar.getContentDescription();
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
                int j0 = ((p3a) this.f).y.j0();
                if (j0 > 0) {
                    return 1.0f / j0;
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
                yc2 yc2Var = (yc2) viewGroup;
                oc2 oc2Var = yc2Var.D4;
                if (yc2Var.Q5.I3()) {
                    f = oc2Var.b;
                    i = oc2Var.f;
                    i2 = m3a.E;
                } else if (z77.Q4(yc2Var.Q5.k)) {
                    if (yc2Var.C4) {
                        s3a s3aVar = yc2Var.E4;
                        return s3aVar.a / s3aVar.g;
                    }
                    f = oc2Var.b;
                    i = oc2Var.f;
                    i2 = m3a.E;
                } else if (yc2Var.Q5.g4()) {
                    return yc2Var.Q5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((p3a) viewGroup).getProgress();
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
                yc2 yc2Var = (yc2) viewGroup;
                s3a s3aVar = yc2Var.E4;
                oc2 oc2Var = yc2Var.D4;
                if (yc2Var.Q5.I3()) {
                    oc2Var.g(f);
                } else if (z77.Q4(yc2Var.Q5.k)) {
                    if (yc2Var.C4) {
                        s3aVar.f(false, f);
                    } else {
                        oc2Var.g(f);
                    }
                } else if (yc2Var.Q5.g4()) {
                    if (yc2Var.C4) {
                        if (s3aVar != null) {
                            s3aVar.f(false, f);
                        }
                    } else if (oc2Var != null) {
                        oc2Var.g(f);
                    }
                    yc2Var.Q5.b0 = f;
                } else {
                    return;
                }
                yc2Var.g(f);
                yc2Var.invalidate();
                return;
            default:
                p3a p3aVar = (p3a) viewGroup;
                p3aVar.x = true;
                p3aVar.setProgress(f);
                p3aVar.f(true, f);
                p3aVar.x = false;
                return;
        }
    }

    public u7(p3a p3aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = p3aVar;
    }
}
