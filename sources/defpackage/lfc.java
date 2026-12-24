package defpackage;
public final class lfc implements Runnable {
    public final byte a;
    public final fc7 b;
    public final long c;
    public final String d;

    public lfc(fc7 fc7Var, long j, String str, byte b) {
        this.a = b;
        this.b = fc7Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        fc7 fc7Var = this.b;
        switch (b) {
            case 0:
                xw7 f = xw7.f(fc7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, fc7Var, valueOf, str, bool, bool);
                return;
            default:
                tfc.h(fc7Var, j, str);
                return;
        }
    }
}
