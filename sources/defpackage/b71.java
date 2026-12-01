package defpackage;
public final class b71 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final rt c;
    public final long[] d;
    public final c71 e;

    public b71(boolean[] zArr, rt rtVar, long[] jArr, c71 c71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = rtVar;
        this.d = jArr;
        this.e = c71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gl.d3(new b71(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                c71 c71Var = this.e;
                if (i > 0) {
                    gl.e3(new gs0(c71Var, (byte) 15), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    c71Var.dismiss();
                    return;
                }
        }
    }
}
