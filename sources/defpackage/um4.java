package defpackage;
public final class um4 implements Runnable {
    public final byte a;
    public final vm4 b;

    public um4(vm4 vm4Var, byte b) {
        this.a = b;
        this.b = vm4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vm4 vm4Var = this.b;
        switch (b) {
            case 0:
                vm4Var.d();
                return;
            case 1:
                vm4Var.a();
                return;
            default:
                vm4Var.b(vm4Var.H);
                return;
        }
    }
}
