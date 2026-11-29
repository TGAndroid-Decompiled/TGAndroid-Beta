package defpackage;
public final class mk7 implements Runnable {
    public final byte a;
    public final uk7 b;

    public mk7(uk7 uk7Var, byte b) {
        this.a = b;
        this.b = uk7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uk7 uk7Var = this.b;
        switch (b) {
            case 0:
                uk7Var.dismiss();
                return;
            case 1:
                uk7Var.c1(true, false);
                return;
            default:
                uk7Var.c1(true, false);
                return;
        }
    }
}
