package defpackage;
public final class kd6 implements Runnable {
    public final byte a;
    public final ou5 b;
    public final td6 c;

    public kd6(ou5 ou5Var, td6 td6Var, byte b) {
        this.a = b;
        this.b = ou5Var;
        this.c = td6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        td6 td6Var = this.c;
        ou5 ou5Var = this.b;
        switch (b) {
            case 0:
                ou5Var.run();
                td6Var.a();
                return;
            default:
                ou5Var.run();
                td6Var.a();
                return;
        }
    }
}
