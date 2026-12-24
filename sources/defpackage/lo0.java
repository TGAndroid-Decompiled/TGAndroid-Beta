package defpackage;
public final class lo0 implements Runnable {
    public final byte a;
    public final ap0 b;

    public lo0(ap0 ap0Var, byte b) {
        this.a = b;
        this.b = ap0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ap0 ap0Var = this.b;
        switch (b) {
            case 0:
                ap0Var.a(null);
                return;
            default:
                bm.g3(new lo0(ap0Var, (byte) 0));
                return;
        }
    }
}
