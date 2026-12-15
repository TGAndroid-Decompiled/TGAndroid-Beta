package defpackage;
public final class tcc implements Runnable {
    public final byte a;
    public final ab7 b;
    public final long c;
    public final String d;

    public tcc(ab7 ab7Var, long j, String str, byte b) {
        this.a = b;
        this.b = ab7Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        ab7 ab7Var = this.b;
        switch (b) {
            case 0:
                rv7 f = rv7.f(ab7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, ab7Var, valueOf, str, bool, bool);
                return;
            default:
                adc.h(ab7Var, j, str);
                return;
        }
    }
}
