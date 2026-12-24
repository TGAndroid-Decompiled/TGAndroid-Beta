package defpackage;
public final class ko6 implements Runnable {
    public final byte a;
    public final k56 b;
    public final to6 c;

    public ko6(k56 k56Var, to6 to6Var, byte b) {
        this.a = b;
        this.b = k56Var;
        this.c = to6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        to6 to6Var = this.c;
        k56 k56Var = this.b;
        switch (b) {
            case 0:
                k56Var.run();
                to6Var.a();
                return;
            default:
                k56Var.run();
                to6Var.a();
                return;
        }
    }
}
