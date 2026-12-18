package defpackage;
public final class vg4 implements Runnable {
    public final byte a;
    public final ah4 b;

    public vg4(ah4 ah4Var, byte b) {
        this.a = b;
        this.b = ah4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ah4 ah4Var = this.b;
        switch (b) {
            case 0:
                ah4Var.a0 = false;
                ah4Var.W = true;
                ah4Var.g();
                return;
            default:
                ah4Var.post(new vg4(ah4Var, (byte) 0));
                return;
        }
    }
}
