package defpackage;
public final class rj6 implements Runnable {
    public final byte a;
    public final sj6 b;
    public final wj6 c;

    public rj6(sj6 sj6Var, wj6 wj6Var, byte b) {
        this.a = b;
        this.b = sj6Var;
        this.c = wj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wj6 wj6Var = this.c;
        sj6 sj6Var = this.b;
        switch (b) {
            case 0:
                sj6Var.l(wj6Var, false);
                return;
            default:
                sj6Var.l(wj6Var, false);
                return;
        }
    }
}
