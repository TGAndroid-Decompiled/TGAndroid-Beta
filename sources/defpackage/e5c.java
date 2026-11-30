package defpackage;
public final class e5c implements Runnable {
    public final byte a;
    public final y57 b;
    public final long c;
    public final String d;

    public e5c(y57 y57Var, long j, String str, byte b) {
        this.a = b;
        this.b = y57Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        y57 y57Var = this.b;
        switch (b) {
            case 0:
                ep7 f = ep7.f(y57Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(116, y57Var, valueOf, str, bool, bool);
                return;
            default:
                l5c.g(y57Var, j, str);
                return;
        }
    }
}
