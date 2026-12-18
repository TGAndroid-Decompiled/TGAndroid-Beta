package defpackage;
public final class m18 implements Runnable {
    public final byte a;
    public final v18 b;

    public m18(v18 v18Var, byte b) {
        this.a = b;
        this.b = v18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v18 v18Var = this.b;
        switch (b) {
            case 0:
            case 2:
                v18Var.c();
                return;
            case 1:
                v18Var.getClass();
                v18Var.i = new m18(v18Var, (byte) 2);
                return;
            default:
                v18Var.o();
                return;
        }
    }
}
