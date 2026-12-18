package defpackage;
public final class glc implements Runnable {
    public final byte a;
    public final ug7 b;
    public final long c;
    public final String d;

    public glc(ug7 ug7Var, long j, String str, byte b) {
        this.a = b;
        this.b = ug7Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        ug7 ug7Var = this.b;
        switch (b) {
            case 0:
                v18 f = v18.f(ug7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, ug7Var, valueOf, str, bool, bool);
                return;
            default:
                nlc.h(ug7Var, j, str);
                return;
        }
    }
}
