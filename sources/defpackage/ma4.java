package defpackage;
public final class ma4 implements Runnable {
    public final byte a;
    public final ra4 b;

    public ma4(ra4 ra4Var, byte b) {
        this.a = b;
        this.b = ra4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ra4 ra4Var = this.b;
        switch (b) {
            case 0:
                ra4Var.U = false;
                ra4Var.T = true;
                ra4Var.g();
                return;
            default:
                ra4Var.post(new ma4(ra4Var, (byte) 0));
                return;
        }
    }
}
