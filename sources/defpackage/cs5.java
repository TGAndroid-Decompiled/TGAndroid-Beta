package defpackage;
public final class cs5 implements Runnable {
    public final byte a;
    public final es5 b;
    public final o48 c;

    public cs5(es5 es5Var, o48 o48Var, byte b) {
        this.a = b;
        this.b = es5Var;
        this.c = o48Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o48 o48Var = this.c;
        es5 es5Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new cs5(es5Var, o48Var, (byte) 1));
                return;
            default:
                es5Var.i = o48Var.a;
                return;
        }
    }
}
