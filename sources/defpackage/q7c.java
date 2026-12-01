package defpackage;
public final class q7c implements Runnable {
    public final byte a;
    public final a87 b;
    public final long c;
    public final String d;

    public q7c(a87 a87Var, long j, String str, byte b) {
        this.a = b;
        this.b = a87Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        a87 a87Var = this.b;
        switch (b) {
            case 0:
                nr7 f = nr7.f(a87Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(116, a87Var, valueOf, str, bool, bool);
                return;
            default:
                x7c.h(a87Var, j, str);
                return;
        }
    }
}
