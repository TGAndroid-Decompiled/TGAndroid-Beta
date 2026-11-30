package defpackage;
public final class q61 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final st c;
    public final long[] d;
    public final r61 e;

    public q61(boolean[] zArr, st stVar, long[] jArr, r61 r61Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = stVar;
        this.d = jArr;
        this.e = r61Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hl.d3(new q61(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                r61 r61Var = this.e;
                if (i > 0) {
                    hl.e3(new fv0(r61Var, (byte) 13), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    r61Var.dismiss();
                    return;
                }
        }
    }
}
