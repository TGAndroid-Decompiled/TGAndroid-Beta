package defpackage;
public final class m28 implements Runnable {
    public final byte a;
    public final v28 b;

    public m28(v28 v28Var, byte b) {
        this.a = b;
        this.b = v28Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v28 v28Var = this.b;
        switch (b) {
            case 0:
            case 2:
                v28Var.c();
                return;
            case 1:
                v28Var.getClass();
                v28Var.i = new m28(v28Var, (byte) 2);
                return;
            default:
                v28Var.o();
                return;
        }
    }
}
