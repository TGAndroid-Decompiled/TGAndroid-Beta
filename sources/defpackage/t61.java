package defpackage;
public final class t61 implements Runnable {
    public final byte a;
    public final a71 b;

    public t61(a71 a71Var, byte b) {
        this.a = b;
        this.b = a71Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a71 a71Var = this.b;
        switch (b) {
            case 0:
                a71Var.r0();
                return;
            case 1:
                a71Var.v0();
                return;
            default:
                t61 t61Var = a71Var.e;
                an.r(t61Var);
                an.i3(t61Var, 5000L);
                return;
        }
    }
}
