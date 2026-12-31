package defpackage;
public final class o79 implements Runnable {
    public final byte a;
    public final xp0 b;
    public final d79 c;

    public o79(xp0 xp0Var, d79 d79Var, byte b) {
        this.a = b;
        this.b = xp0Var;
        this.c = d79Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d79 d79Var = this.c;
        xp0 xp0Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new o79(xp0Var, d79Var, (byte) 1));
                return;
            default:
                xp0Var.removeView(d79Var);
                return;
        }
    }
}
