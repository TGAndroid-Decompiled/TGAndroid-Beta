package defpackage;
public final class t0f implements Runnable {
    public final byte a;
    public final dc7 b;
    public final long c;
    public final String d;

    public t0f(dc7 dc7Var, long j, String str, byte b) {
        this.a = b;
        this.b = dc7Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        dc7 dc7Var = this.b;
        switch (b) {
            case 0:
                ex7 f = ex7.f(dc7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, dc7Var, valueOf, str, bool, bool);
                return;
            default:
                a1f.h(dc7Var, j, str);
                return;
        }
    }
}
