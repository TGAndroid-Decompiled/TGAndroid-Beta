package defpackage;
public final class u18 implements Runnable {
    public final byte a;
    public final w18 b;
    public final px c;

    public u18(w18 w18Var, px pxVar, byte b) {
        this.a = b;
        this.b = w18Var;
        this.c = pxVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        px pxVar = this.c;
        w18 w18Var = this.b;
        switch (b) {
            case 0:
                w18Var.p(pxVar, true);
                return;
            default:
                w18Var.f.f(new u18(w18Var, pxVar, (byte) 0));
                return;
        }
    }
}
