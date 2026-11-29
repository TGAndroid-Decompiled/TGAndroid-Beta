package defpackage;
public final class o5c implements Runnable {
    public final byte a;
    public final s67 b;
    public final long c;
    public final String d;

    public o5c(s67 s67Var, long j, String str, byte b) {
        this.a = b;
        this.b = s67Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        s67 s67Var = this.b;
        switch (b) {
            case 0:
                op7 f = op7.f(s67Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(116, s67Var, valueOf, str, bool, bool);
                return;
            default:
                v5c.g(s67Var, j, str);
                return;
        }
    }
}
