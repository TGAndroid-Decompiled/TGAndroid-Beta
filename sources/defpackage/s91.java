package defpackage;
public final class s91 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final wga c;
    public final long[] d;
    public final t91 e;

    public s91(boolean[] zArr, wga wgaVar, long[] jArr, t91 t91Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = wgaVar;
        this.d = jArr;
        this.e = t91Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cn.g3(new s91(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                t91 t91Var = this.e;
                if (i > 0) {
                    cn.h3(new qu0(t91Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    t91Var.dismiss();
                    return;
                }
        }
    }
}
