package defpackage;
public final class d9f implements Runnable {
    public final byte a;
    public final z77 b;
    public final long c;
    public final String d;

    public d9f(z77 z77Var, long j, String str, byte b) {
        this.a = b;
        this.b = z77Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        z77 z77Var = this.b;
        switch (b) {
            case 0:
                ws7 f = ws7.f(z77Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, z77Var, valueOf, str, bool, bool);
                return;
            default:
                k9f.h(z77Var, j, str);
                return;
        }
    }
}
