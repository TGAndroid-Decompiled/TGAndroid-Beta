package defpackage;
public final class sh6 implements Runnable {
    public final byte a;
    public final pz5 b;
    public final bi6 c;

    public sh6(pz5 pz5Var, bi6 bi6Var, byte b) {
        this.a = b;
        this.b = pz5Var;
        this.c = bi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bi6 bi6Var = this.c;
        pz5 pz5Var = this.b;
        switch (b) {
            case 0:
                pz5Var.run();
                bi6Var.a();
                return;
            default:
                pz5Var.run();
                bi6Var.a();
                return;
        }
    }
}
