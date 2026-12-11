package defpackage;

import org.telegram.ui.ActionBar.e;
public final class hr1 implements Runnable {
    public final byte a;
    public final ir1 b;
    public final int c;
    public final boolean d;
    public final ec9 e;
    public final float f;
    public final float h;
    public final sc9 n;

    public hr1(ir1 ir1Var, int i, boolean z, ec9 ec9Var, float f, float f2, sc9 sc9Var, byte b) {
        this.a = b;
        this.b = ir1Var;
        this.c = i;
        this.d = z;
        this.e = ec9Var;
        this.f = f;
        this.h = f2;
        this.n = sc9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                am.g3(new hr1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                hw1 hw1Var = this.b.s;
                rg0 M6 = hw1Var.M6(this.c, true);
                if (this.d) {
                    i = ((e) hw1Var).currentAccount;
                    oc9.d(hw1Var, this.e, M6, null, this.f, this.h, this.n, i, 1);
                    oc9.f();
                    return;
                }
                return;
        }
    }
}
