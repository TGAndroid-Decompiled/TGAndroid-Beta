package defpackage;
public final class pf implements Runnable {
    public final byte a;
    public final vm7 b;

    public pf(vm7 vm7Var, byte b) {
        this.a = b;
        this.b = vm7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vm7 vm7Var = this.b;
        switch (b) {
            case 0:
                vm7Var.p(false);
                return;
            case 1:
                vm7Var.p(false);
                return;
            default:
                vm7Var.p(true);
                return;
        }
    }
}
