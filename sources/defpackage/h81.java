package defpackage;
public final class h81 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final u6a c;
    public final long[] d;
    public final i81 e;

    public h81(boolean[] zArr, u6a u6aVar, long[] jArr, i81 i81Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = u6aVar;
        this.d = jArr;
        this.e = i81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                nm.h3(new h81(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                i81 i81Var = this.e;
                if (i > 0) {
                    nm.i3(new nt0(i81Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    i81Var.dismiss();
                    return;
                }
        }
    }
}
