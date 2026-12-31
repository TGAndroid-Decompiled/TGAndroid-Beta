package defpackage;
public final class rw5 implements Runnable {
    public final byte a;
    public final n7 b;

    public rw5(n7 n7Var, byte b) {
        this.a = b;
        this.b = n7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n7 n7Var = this.b;
        switch (b) {
            case 0:
                pm.J3(n7Var);
                return;
            case 1:
                pm.J3(n7Var);
                return;
            case 2:
                pm.J3(n7Var);
                return;
            default:
                pm.J3(n7Var);
                return;
        }
    }
}
