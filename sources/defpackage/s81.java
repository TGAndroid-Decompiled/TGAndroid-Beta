package defpackage;
public final class s81 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final gfa c;
    public final long[] d;
    public final t81 e;

    public s81(boolean[] zArr, gfa gfaVar, long[] jArr, t81 t81Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = gfaVar;
        this.d = jArr;
        this.e = t81Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cm.f3(new s81(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                t81 t81Var = this.e;
                if (i > 0) {
                    cm.g3(new rt0(t81Var, (byte) 15), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    t81Var.dismiss();
                    return;
                }
        }
    }
}
