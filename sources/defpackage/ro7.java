package defpackage;
public final class ro7 implements Runnable {
    public final byte a;
    public final yo7 b;

    public ro7(yo7 yo7Var, byte b) {
        this.a = b;
        this.b = yo7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yo7 yo7Var = this.b;
        switch (b) {
            case 0:
                yo7Var.dismiss();
                return;
            case 1:
                yo7Var.W0(true, false);
                return;
            default:
                yo7Var.W0(true, false);
                return;
        }
    }
}
