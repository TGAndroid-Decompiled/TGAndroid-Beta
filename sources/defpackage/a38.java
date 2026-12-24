package defpackage;
public final class a38 implements Runnable {
    public final byte a;
    public final j38 b;

    public a38(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
            case 2:
                j38Var.c();
                return;
            case 1:
                j38Var.getClass();
                j38Var.i = new a38(j38Var, (byte) 2);
                return;
            default:
                j38Var.o();
                return;
        }
    }
}
