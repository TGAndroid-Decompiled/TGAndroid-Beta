package defpackage;
public final class o6e implements Runnable {
    public final byte a;
    public final vh7 b;
    public final long c;
    public final String d;

    public o6e(vh7 vh7Var, long j, String str, byte b) {
        this.a = b;
        this.b = vh7Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        vh7 vh7Var = this.b;
        switch (b) {
            case 0:
                e38 f = e38.f(vh7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, vh7Var, valueOf, str, bool, bool);
                return;
            default:
                v6e.h(vh7Var, j, str);
                return;
        }
    }
}
