package defpackage;
public final class cmc implements Runnable {
    public final byte a;
    public final qh7 b;
    public final long c;
    public final String d;

    public cmc(qh7 qh7Var, long j, String str, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                v28 f = v28.f(qh7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, qh7Var, valueOf, str, bool, bool);
                return;
            default:
                jmc.h(qh7Var, j, str);
                return;
        }
    }
}
