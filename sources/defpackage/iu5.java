package defpackage;
public final class iu5 implements Runnable {
    public final byte a;
    public final ku5 b;
    public final z78 c;

    public iu5(ku5 ku5Var, z78 z78Var, byte b) {
        this.a = b;
        this.b = ku5Var;
        this.c = z78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z78 z78Var = this.c;
        ku5 ku5Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new iu5(ku5Var, z78Var, (byte) 1));
                return;
            default:
                ku5Var.i = z78Var.a;
                return;
        }
    }
}
