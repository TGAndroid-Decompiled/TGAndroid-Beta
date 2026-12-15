package defpackage;
public final class uo7 implements Runnable {
    public final byte a;
    public final bp7 b;

    public uo7(bp7 bp7Var, byte b) {
        this.a = b;
        this.b = bp7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bp7 bp7Var = this.b;
        switch (b) {
            case 0:
                bp7Var.dismiss();
                return;
            case 1:
                bp7Var.W0(true, false);
                return;
            default:
                bp7Var.W0(true, false);
                return;
        }
    }
}
