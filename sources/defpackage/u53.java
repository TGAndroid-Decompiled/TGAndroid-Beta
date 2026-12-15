package defpackage;
public final class u53 implements Runnable {
    public final byte a;
    public final a53 b;
    public final oz4 c;

    public u53(a53 a53Var, oz4 oz4Var, byte b) {
        this.a = b;
        this.b = a53Var;
        this.c = oz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        a53 a53Var = this.b;
        switch (b) {
            case 0:
                a53Var.M(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new nz4("No provider data returned", (byte) 2);
                }
                a53Var.M(obj);
                return;
            default:
                a53Var.M(obj);
                return;
        }
    }
}
