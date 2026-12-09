package defpackage;
public final class bo9 implements Runnable {
    public final byte a;
    public final so9 b;

    public bo9(so9 so9Var, byte b) {
        this.a = b;
        this.b = so9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        so9 so9Var = this.b;
        switch (b) {
            case 0:
                so9Var.G0();
                return;
            case 1:
                if (so9Var.L0 != 0) {
                    so9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (so9Var.L0 != 1) {
                    so9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (so9Var.L0 != 2) {
                    so9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                so9Var.n0();
                return;
            case 5:
                so9Var.w0(2147483646, 0, true);
                pc7 pc7Var = so9Var.P0;
                if (pc7Var != null) {
                    pc7Var.f(false);
                    so9Var.P0 = null;
                    return;
                }
                return;
            default:
                so9Var.w0(0, 0, false);
                pc7 pc7Var2 = so9Var.P0;
                if (pc7Var2 != null) {
                    pc7Var2.f(true);
                    so9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
