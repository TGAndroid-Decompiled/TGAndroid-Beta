package defpackage;
public final class n71 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final eu c;
    public final long[] d;
    public final o71 e;

    public n71(boolean[] zArr, eu euVar, long[] jArr, o71 o71Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = euVar;
        this.d = jArr;
        this.e = o71Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ol.d3(new n71(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                o71 o71Var = this.e;
                if (i > 0) {
                    ol.e3(new ss0(o71Var, (byte) 15), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    o71Var.dismiss();
                    return;
                }
        }
    }
}
