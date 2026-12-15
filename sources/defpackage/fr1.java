package defpackage;

import org.telegram.ui.ActionBar.e;
public final class fr1 implements Runnable {
    public final byte a;
    public final gr1 b;
    public final int c;
    public final boolean d;
    public final jd9 e;
    public final float f;
    public final float h;
    public final xd9 n;

    public fr1(gr1 gr1Var, int i, boolean z, jd9 jd9Var, float f, float f2, xd9 xd9Var, byte b) {
        this.a = b;
        this.b = gr1Var;
        this.c = i;
        this.d = z;
        this.e = jd9Var;
        this.f = f;
        this.h = f2;
        this.n = xd9Var;
    }

    @Override
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                bm.g3(new fr1(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 1), 50L);
                return;
            default:
                gw1 gw1Var = this.b.s;
                rg0 K6 = gw1Var.K6(this.c, true);
                if (this.d) {
                    i = ((e) gw1Var).currentAccount;
                    td9.d(gw1Var, this.e, K6, null, this.f, this.h, this.n, i, 1);
                    td9.f();
                    return;
                }
                return;
        }
    }
}
