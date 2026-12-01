package defpackage;
public final class t18 implements Runnable {
    public final byte a;
    public final v18 b;
    public final px c;

    public t18(v18 v18Var, px pxVar, byte b) {
        this.a = b;
        this.b = v18Var;
        this.c = pxVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        px pxVar = this.c;
        v18 v18Var = this.b;
        switch (b) {
            case 0:
                v18Var.p(pxVar, true);
                return;
            default:
                v18Var.f.f(new t18(v18Var, pxVar, (byte) 0));
                return;
        }
    }
}
