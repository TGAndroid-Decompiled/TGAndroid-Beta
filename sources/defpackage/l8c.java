package defpackage;
public final class l8c implements Runnable {
    public final byte a;
    public final u87 b;
    public final long c;
    public final String d;

    public l8c(u87 u87Var, long j, String str, byte b) {
        this.a = b;
        this.b = u87Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        u87 u87Var = this.b;
        switch (b) {
            case 0:
                es7 f = es7.f(u87Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(116, u87Var, valueOf, str, bool, bool);
                return;
            default:
                s8c.h(u87Var, j, str);
                return;
        }
    }
}
