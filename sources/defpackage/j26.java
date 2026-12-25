package defpackage;
public final class j26 implements Runnable {
    public final byte a;
    public final l26 b;
    public final fh8 c;

    public j26(l26 l26Var, fh8 fh8Var, byte b) {
        this.a = b;
        this.b = l26Var;
        this.c = fh8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fh8 fh8Var = this.c;
        l26 l26Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new j26(l26Var, fh8Var, (byte) 1));
                return;
            default:
                l26Var.i = fh8Var.a;
                return;
        }
    }
}
