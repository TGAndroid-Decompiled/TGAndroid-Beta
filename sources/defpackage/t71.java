package defpackage;
public final class t71 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ku c;
    public final long[] d;
    public final u71 e;

    public t71(boolean[] zArr, ku kuVar, long[] jArr, u71 u71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = kuVar;
        this.d = jArr;
        this.e = u71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ul.e3(new t71(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                u71 u71Var = this.e;
                if (i > 0) {
                    ul.f3(new ys0(u71Var, (byte) 15), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    u71Var.dismiss();
                    return;
                }
        }
    }
}
