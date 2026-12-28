package defpackage;
public final class b36 implements Runnable {
    public final byte a;
    public final g36 b;
    public final tad c;
    public final long d;

    public b36(g36 g36Var, tad tadVar, long j, byte b) {
        this.a = b;
        this.b = g36Var;
        this.c = tadVar;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tad tadVar = this.c;
        g36 g36Var = this.b;
        switch (b) {
            case 0:
                gj7.w1(g36Var.a).q4(tadVar.users, false);
                xr0.b(g36Var.a).c(this.d, tadVar.bot_id, tadVar.query_id, false);
                return;
            default:
                gj7.w1(g36Var.a).q4(tadVar.users, false);
                xr0.b(g36Var.a).c(this.d, tadVar.bot_id, tadVar.query_id, false);
                return;
        }
    }
}
