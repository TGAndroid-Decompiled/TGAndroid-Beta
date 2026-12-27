package defpackage;
public final class m91 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final pga c;
    public final long[] d;
    public final n91 e;

    public m91(boolean[] zArr, pga pgaVar, long[] jArr, n91 n91Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = pgaVar;
        this.d = jArr;
        this.e = n91Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                an.h3(new m91(this.b, this.c, this.d, this.e, (byte) 1));
                return;
            default:
                this.b[0] = true;
                this.c.f(1.0f);
                long[] jArr = this.d;
                int i = (jArr[0] > 0L ? 1 : (jArr[0] == 0L ? 0 : -1));
                n91 n91Var = this.e;
                if (i > 0) {
                    an.i3(new lu0(n91Var, (byte) 17), Math.max(0L, 1000 - (System.currentTimeMillis() - jArr[0])));
                    return;
                } else {
                    n91Var.dismiss();
                    return;
                }
        }
    }
}
