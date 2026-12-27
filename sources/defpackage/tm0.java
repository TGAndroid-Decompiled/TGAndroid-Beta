package defpackage;
public final class tm0 implements eke {
    public final byte a;
    public final vm0 b;

    public tm0(vm0 vm0Var, byte b) {
        this.a = b;
        this.b = vm0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vm0 vm0Var = this.b;
        switch (b) {
            case 0:
                if (vm0Var.d.isEmpty()) {
                    hi3 hi3Var = vm0Var.h;
                    hi3Var.getClass();
                    hi3Var.b();
                    je3.c();
                    return;
                }
                vm0Var.s = true;
                return;
            case 1:
                vm0Var.r++;
                vm0Var.u();
                return;
            default:
                o95 o95Var = vm0Var.n;
                if (o95Var != null) {
                    o95Var.a();
                }
                vm0Var.d.clear();
                return;
        }
    }
}
