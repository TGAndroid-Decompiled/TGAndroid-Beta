package defpackage;
public final class k8c implements Runnable {
    public final byte a;
    public final s87 b;
    public final long c;
    public final String d;

    public k8c(s87 s87Var, long j, String str, byte b) {
        this.a = b;
        this.b = s87Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        s87 s87Var = this.b;
        switch (b) {
            case 0:
                ds7 f = ds7.f(s87Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(116, s87Var, valueOf, str, bool, bool);
                return;
            default:
                r8c.h(s87Var, j, str);
                return;
        }
    }
}
