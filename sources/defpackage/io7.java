package defpackage;
public final class io7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final int c;

    public io7(ep7 ep7Var, int i, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        ap7 ap7Var;
        byte b = this.a;
        int i = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                if (!ep7Var.h && (ap7Var = ep7Var.b[i].f) != null) {
                    ap7Var.post(new io7(ep7Var, i, (byte) 2));
                    return;
                }
                return;
            case 1:
                ep7Var.O0(i);
                ep7Var.M0(i);
                return;
            default:
                ep7Var.M0(i);
                return;
        }
    }
}
