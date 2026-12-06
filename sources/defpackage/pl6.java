package defpackage;
public final class pl6 implements Runnable {
    public final byte a;
    public final cm3 b;

    public pl6(cm3 cm3Var, byte b) {
        this.a = b;
        this.b = cm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cm3 cm3Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new pl6(cm3Var, (byte) 1));
                return;
            default:
                cm3Var.a("CANCELLED");
                return;
        }
    }
}
