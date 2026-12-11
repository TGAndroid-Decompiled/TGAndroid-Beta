package defpackage;
public final class tac implements Runnable {
    public final byte a;
    public final ca7 b;
    public final long c;
    public final String d;

    public tac(ca7 ca7Var, long j, String str, byte b) {
        this.a = b;
        this.b = ca7Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        ca7 ca7Var = this.b;
        switch (b) {
            case 0:
                ru7 f = ru7.f(ca7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, ca7Var, valueOf, str, bool, bool);
                return;
            default:
                abc.h(ca7Var, j, str);
                return;
        }
    }
}
