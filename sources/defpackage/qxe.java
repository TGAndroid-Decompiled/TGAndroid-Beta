package defpackage;
public final class qxe implements Runnable {
    public final byte a;
    public final xa7 b;
    public final long c;
    public final String d;

    public qxe(xa7 xa7Var, long j, String str, byte b) {
        this.a = b;
        this.b = xa7Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        xa7 xa7Var = this.b;
        switch (b) {
            case 0:
                yv7 f = yv7.f(xa7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, xa7Var, valueOf, str, bool, bool);
                return;
            default:
                xxe.h(xa7Var, j, str);
                return;
        }
    }
}
