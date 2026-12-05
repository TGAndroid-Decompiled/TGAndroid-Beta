package defpackage;
public final class lu9 implements Runnable {
    public final byte a;
    public final ou9 b;

    public lu9(ou9 ou9Var, byte b) {
        this.a = b;
        this.b = ou9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ou9 ou9Var = this.b;
        switch (b) {
            case 0:
                if (ou9Var.W != 0) {
                    ou9Var.V = true;
                    return;
                }
                return;
            default:
                ou9Var.c();
                return;
        }
    }
}
