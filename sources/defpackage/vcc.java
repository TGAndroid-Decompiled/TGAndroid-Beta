package defpackage;
public final class vcc implements Runnable {
    public final byte a;
    public final bb7 b;
    public final long c;
    public final String d;

    public vcc(bb7 bb7Var, long j, String str, byte b) {
        this.a = b;
        this.b = bb7Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        bb7 bb7Var = this.b;
        switch (b) {
            case 0:
                sv7 f = sv7.f(bb7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, bb7Var, valueOf, str, bool, bool);
                return;
            default:
                cdc.h(bb7Var, j, str);
                return;
        }
    }
}
