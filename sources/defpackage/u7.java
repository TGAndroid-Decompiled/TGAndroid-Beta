package defpackage;

import android.view.ViewGroup;
public final class u7 extends vm4 {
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
                return xta.a(((v7) viewGroup).getSpeed()) + "x  " + ve6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                n3a n3aVar = ((o3a) viewGroup).y;
                if (n3aVar == null) {
                    return null;
                }
                return n3aVar.getContentDescription();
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
                int j0 = ((o3a) this.f).y.j0();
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
                    i2 = l3a.E;
                } else if (a87.Q4(yc2Var.Q5.k)) {
                    if (yc2Var.C4) {
                        r3a r3aVar = yc2Var.E4;
                        return r3aVar.a / r3aVar.g;
                    }
                    f = oc2Var.b;
                    i = oc2Var.f;
                    i2 = l3a.E;
                } else if (yc2Var.Q5.g4()) {
                    return yc2Var.Q5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((o3a) viewGroup).getProgress();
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
                r3a r3aVar = yc2Var.E4;
                oc2 oc2Var = yc2Var.D4;
                if (yc2Var.Q5.I3()) {
                    oc2Var.g(f);
                } else if (a87.Q4(yc2Var.Q5.k)) {
                    if (yc2Var.C4) {
                        r3aVar.f(false, f);
                    } else {
                        oc2Var.g(f);
                    }
                } else if (yc2Var.Q5.g4()) {
                    if (yc2Var.C4) {
                        if (r3aVar != null) {
                            r3aVar.f(false, f);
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
                o3a o3aVar = (o3a) viewGroup;
                o3aVar.x = true;
                o3aVar.setProgress(f);
                o3aVar.f(true, f);
                o3aVar.x = false;
                return;
        }
    }

    public u7(o3a o3aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = o3aVar;
    }
}
