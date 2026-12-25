package defpackage;
public final class q91 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final xfa c;
    public final long[] d;
    public final r91 e;

    public q91(boolean[] zArr, xfa xfaVar, long[] jArr, r91 r91Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = xfaVar;
        this.d = jArr;
        this.e = r91Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cn.g3(new q91(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                r91 r91Var = this.e;
                if (i > 0) {
                    cn.h3(new pu0(r91Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    r91Var.dismiss();
                    return;
                }
        }
    }
}
