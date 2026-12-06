package defpackage;
public final class q99 implements Runnable {
    public final byte a;
    public final mp0 b;
    public final g99 c;

    public q99(mp0 mp0Var, g99 g99Var, byte b) {
        this.a = b;
        this.b = mp0Var;
        this.c = g99Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g99 g99Var = this.c;
        mp0 mp0Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new q99(mp0Var, g99Var, (byte) 1));
                return;
            default:
                mp0Var.removeView(g99Var);
                return;
        }
    }
}
