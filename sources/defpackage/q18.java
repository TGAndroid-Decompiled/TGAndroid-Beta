package defpackage;
public final class q18 implements Runnable {
    public final byte a;
    public final s18 b;
    public final px c;

    public q18(s18 s18Var, px pxVar, byte b) {
        this.a = b;
        this.b = s18Var;
        this.c = pxVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        px pxVar = this.c;
        s18 s18Var = this.b;
        switch (b) {
            case 0:
                s18Var.p(pxVar, true);
                return;
            default:
                s18Var.f.f(new q18(s18Var, pxVar, (byte) 0));
                return;
        }
    }
}
