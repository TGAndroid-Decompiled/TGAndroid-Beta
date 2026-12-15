package defpackage;
public final class b81 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final p7a c;
    public final long[] d;
    public final c81 e;

    public b81(boolean[] zArr, p7a p7aVar, long[] jArr, c81 c81Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = p7aVar;
        this.d = jArr;
        this.e = c81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bm.f3(new b81(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                c81 c81Var = this.e;
                if (i > 0) {
                    bm.g3(new ct0(c81Var, (byte) 16), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    c81Var.dismiss();
                    return;
                }
        }
    }
}
