package defpackage;
public final class knc implements Runnable {
    public final byte a;
    public final fi7 b;
    public final long c;
    public final String d;

    public knc(fi7 fi7Var, long j, String str, byte b) {
        this.a = b;
        this.b = fi7Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        fi7 fi7Var = this.b;
        switch (b) {
            case 0:
                j38 f = j38.f(fi7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, fi7Var, valueOf, str, bool, bool);
                return;
            default:
                rnc.h(fi7Var, j, str);
                return;
        }
    }
}
