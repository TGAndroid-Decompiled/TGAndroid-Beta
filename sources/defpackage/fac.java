package defpackage;
public final class fac implements Runnable {
    public final byte a;
    public final k97 b;
    public final long c;
    public final String d;

    public fac(k97 k97Var, long j, String str, byte b) {
        this.a = b;
        this.b = k97Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        k97 k97Var = this.b;
        switch (b) {
            case 0:
                yt7 f = yt7.f(k97Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, k97Var, valueOf, str, bool, bool);
                return;
            default:
                mac.h(k97Var, j, str);
                return;
        }
    }
}
