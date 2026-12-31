package defpackage;
public final class sz5 implements Runnable {
    public final byte a;
    public final wz5 b;
    public final uld c;
    public final long d;

    public sz5(wz5 wz5Var, uld uldVar, long j, byte b) {
        this.a = b;
        this.b = wz5Var;
        this.c = uldVar;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uld uldVar = this.c;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                gg7.w1(wz5Var.a).o4(uldVar.users, false);
                pr0.b(wz5Var.a).c(this.d, uldVar.bot_id, uldVar.query_id, false);
                return;
            default:
                gg7.w1(wz5Var.a).o4(uldVar.users, false);
                pr0.b(wz5Var.a).c(this.d, uldVar.bot_id, uldVar.query_id, false);
                return;
        }
    }
}
