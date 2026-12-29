package defpackage;
public final class c36 implements Runnable {
    public final byte a;
    public final h36 b;
    public final ndd c;
    public final long d;

    public c36(h36 h36Var, ndd nddVar, long j, byte b) {
        this.a = b;
        this.b = h36Var;
        this.c = nddVar;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ndd nddVar = this.c;
        h36 h36Var = this.b;
        switch (b) {
            case 0:
                mk7.w1(h36Var.a).o4(nddVar.users, false);
                xr0.b(h36Var.a).c(this.d, nddVar.bot_id, nddVar.query_id, false);
                return;
            default:
                mk7.w1(h36Var.a).o4(nddVar.users, false);
                xr0.b(h36Var.a).c(this.d, nddVar.bot_id, nddVar.query_id, false);
                return;
        }
    }
}
