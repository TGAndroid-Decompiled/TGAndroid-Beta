package defpackage;
public final class l8c implements Runnable {
    public final byte a;
    public final t87 b;
    public final long c;
    public final String d;

    public l8c(t87 t87Var, long j, String str, byte b) {
        this.a = b;
        this.b = t87Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        t87 t87Var = this.b;
        switch (b) {
            case 0:
                es7 f = es7.f(t87Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(116, t87Var, valueOf, str, bool, bool);
                return;
            default:
                s8c.h(t87Var, j, str);
                return;
        }
    }
}
