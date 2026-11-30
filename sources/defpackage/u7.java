package defpackage;

import android.view.ViewGroup;
public final class u7 extends sl4 {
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
                return lra.a(((v7) viewGroup).getSpeed()) + "x  " + sc6.M0(2131754754, null);
            case 1:
            default:
                return super.d();
            case 2:
                e1a e1aVar = ((f1a) viewGroup).y;
                if (e1aVar == null) {
                    return null;
                }
                return e1aVar.getContentDescription();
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
                int i0 = ((f1a) this.f).y.i0();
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
                ec2 ec2Var = (ec2) viewGroup;
                ub2 ub2Var = ec2Var.D4;
                if (ec2Var.Q5.I3()) {
                    f = ub2Var.b;
                    i = ub2Var.f;
                    i2 = c1a.E;
                } else if (y57.Q4(ec2Var.Q5.k)) {
                    if (ec2Var.C4) {
                        i1a i1aVar = ec2Var.E4;
                        return i1aVar.a / i1aVar.g;
                    }
                    f = ub2Var.b;
                    i = ub2Var.f;
                    i2 = c1a.E;
                } else if (ec2Var.Q5.g4()) {
                    return ec2Var.Q5.b0;
                } else {
                    return 0.0f;
                }
                return f / (i - i2);
            default:
                return ((f1a) viewGroup).getProgress();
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
                ec2 ec2Var = (ec2) viewGroup;
                i1a i1aVar = ec2Var.E4;
                ub2 ub2Var = ec2Var.D4;
                if (ec2Var.Q5.I3()) {
                    ub2Var.g(f);
                } else if (y57.Q4(ec2Var.Q5.k)) {
                    if (ec2Var.C4) {
                        i1aVar.f(false, f);
                    } else {
                        ub2Var.g(f);
                    }
                } else if (ec2Var.Q5.g4()) {
                    if (ec2Var.C4) {
                        if (i1aVar != null) {
                            i1aVar.f(false, f);
                        }
                    } else if (ub2Var != null) {
                        ub2Var.g(f);
                    }
                    ec2Var.Q5.b0 = f;
                } else {
                    return;
                }
                ec2Var.g(f);
                ec2Var.invalidate();
                return;
            default:
                f1a f1aVar = (f1a) viewGroup;
                f1aVar.x = true;
                f1aVar.setProgress(f);
                f1aVar.f(true, f);
                f1aVar.x = false;
                return;
        }
    }

    public u7(f1a f1aVar, boolean z) {
        super(z);
        this.e = (byte) 2;
        this.f = f1aVar;
    }
}
