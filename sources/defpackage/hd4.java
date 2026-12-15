package defpackage;
public final class hd4 implements Runnable {
    public final byte a;
    public final md4 b;

    public hd4(md4 md4Var, byte b) {
        this.a = b;
        this.b = md4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        md4 md4Var = this.b;
        switch (b) {
            case 0:
                md4Var.U = false;
                md4Var.T = true;
                md4Var.g();
                return;
            default:
                md4Var.post(new hd4(md4Var, (byte) 0));
                return;
        }
    }
}
