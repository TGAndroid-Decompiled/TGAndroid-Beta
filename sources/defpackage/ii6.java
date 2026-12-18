package defpackage;
public final class ii6 implements Runnable {
    public final byte a;
    public final ji6 b;
    public final ni6 c;

    public ii6(ji6 ji6Var, ni6 ni6Var, byte b) {
        this.a = b;
        this.b = ji6Var;
        this.c = ni6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ni6 ni6Var = this.c;
        ji6 ji6Var = this.b;
        switch (b) {
            case 0:
                ji6Var.l(ni6Var, false);
                return;
            default:
                ji6Var.l(ni6Var, false);
                return;
        }
    }
}
