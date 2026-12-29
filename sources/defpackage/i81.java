package defpackage;
public final class i81 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final p8a c;
    public final long[] d;
    public final j81 e;

    public i81(boolean[] zArr, p8a p8aVar, long[] jArr, j81 j81Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = p8aVar;
        this.d = jArr;
        this.e = j81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nm.h3(new i81(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                j81 j81Var = this.e;
                if (i > 0) {
                    nm.i3(new nt0(j81Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    j81Var.dismiss();
                    return;
                }
        }
    }
}
