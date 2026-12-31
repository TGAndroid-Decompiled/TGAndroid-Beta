package defpackage;
public final class ao2 implements Runnable {
    public final byte a;
    public final go2 b;
    public final long c;

    public ao2(go2 go2Var, long j, byte b) {
        this.a = b;
        this.b = go2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        go2 go2Var = this.b;
        switch (b) {
            case 0:
                go2Var.f0(j);
                return;
            default:
                go2Var.presentFragment(wu1.ra(j));
                return;
        }
    }
}
