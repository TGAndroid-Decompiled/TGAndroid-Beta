package defpackage;
public final class jy7 implements yt3 {
    public final byte a;
    public final mz7 b;
    public final boolean c;

    public jy7(mz7 mz7Var, boolean z, byte b) {
        this.a = b;
        this.b = mz7Var;
        this.c = z;
    }

    @Override
    public final void a(qsa qsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        mz7 mz7Var = this.b;
        switch (b) {
            case 0:
                vy7 vy7Var = mz7Var.m1;
                if (qsaVar == mz7Var.s1) {
                    mz7Var.s1 = null;
                    if (!z2) {
                        vy7Var.setVisibility(8);
                        j98.e(mz7Var.v1).g();
                        vy7Var.getAdapter().f();
                        return;
                    }
                    return;
                }
                return;
            default:
                fy7 fy7Var = mz7Var.c1;
                if (qsaVar == mz7Var.l1) {
                    mz7Var.l1 = null;
                    if (!z2) {
                        fy7Var.setVisibility(8);
                    }
                    fy7Var.setMaskProvider(null);
                    return;
                }
                return;
        }
    }
}
