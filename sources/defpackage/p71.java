package defpackage;
public final class p71 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final su c;
    public final long[] d;
    public final q71 e;

    public p71(boolean[] zArr, su suVar, long[] jArr, q71 q71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = suVar;
        this.d = jArr;
        this.e = q71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hm.c3(new p71(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                q71 q71Var = this.e;
                if (i > 0) {
                    hm.d3(new vs0(q71Var, (byte) 15), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    q71Var.dismiss();
                    return;
                }
        }
    }
}
