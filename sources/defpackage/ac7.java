package defpackage;
public final class ac7 implements Runnable {
    public final byte a;
    public final pc7 b;

    public ac7(pc7 pc7Var, byte b) {
        this.a = b;
        this.b = pc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pc7 pc7Var = this.b;
        switch (b) {
            case 0:
                pc7Var.l();
                return;
            case 1:
                pc7Var.getClass();
                vxa.f(false);
                vxa vxaVar = pc7Var.i0;
                if (vxaVar != null) {
                    vxaVar.b(pc7Var.F);
                }
                bm.f3(new ac7(pc7Var, (byte) 0));
                return;
            case 2:
                vxa.f(false);
                vxa vxaVar2 = pc7Var.i0;
                if (vxaVar2 != null) {
                    vxaVar2.b(pc7Var.F);
                }
                bm.f3(new ac7(pc7Var, (byte) 3));
                return;
            default:
                pc7Var.k();
                return;
        }
    }
}
