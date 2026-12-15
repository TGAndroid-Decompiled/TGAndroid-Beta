package defpackage;
public final class sn7 implements Runnable {
    public final byte a;
    public final un7 b;

    public sn7(un7 un7Var, byte b) {
        this.a = b;
        this.b = un7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        un7 un7Var = this.b;
        switch (b) {
            case 0:
                un7Var.A();
                return;
            case 1:
                un7Var.a();
                return;
            default:
                un7Var.p(true);
                return;
        }
    }
}
