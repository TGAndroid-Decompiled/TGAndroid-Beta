package defpackage;
public final class l6c implements Runnable {
    public final byte a;
    public final a77 b;
    public final long c;
    public final String d;

    public l6c(a77 a77Var, long j, String str, byte b) {
        this.a = b;
        this.b = a77Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        a77 a77Var = this.b;
        switch (b) {
            case 0:
                lq7 f = lq7.f(a77Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(116, a77Var, valueOf, str, bool, bool);
                return;
            default:
                s6c.h(a77Var, j, str);
                return;
        }
    }
}
