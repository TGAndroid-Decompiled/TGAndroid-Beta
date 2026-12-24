package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ar1 implements Runnable {
    public final byte a;
    public final br1 b;
    public final int c;
    public final boolean d;
    public final hf9 e;
    public final float f;
    public final float h;
    public final vf9 n;

    public ar1(br1 br1Var, int i, boolean z, hf9 hf9Var, float f, float f2, vf9 vf9Var, byte b) {
        this.a = b;
        this.b = br1Var;
        this.c = i;
        this.d = z;
        this.e = hf9Var;
        this.f = f;
        this.h = f2;
        this.n = vf9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                bm.h3(new ar1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                zv1 zv1Var = this.b.s;
                rg0 K6 = zv1Var.K6(this.c, true);
                if (this.d) {
                    i = ((e) zv1Var).currentAccount;
                    rf9.d(zv1Var, this.e, K6, null, this.f, this.h, this.n, i, 1);
                    rf9.f();
                    return;
                }
                return;
        }
    }
}
