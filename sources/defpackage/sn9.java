package defpackage;
public final class sn9 implements Runnable {
    public final byte a;
    public final ko9 b;

    public sn9(ko9 ko9Var, byte b) {
        this.a = b;
        this.b = ko9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ko9 ko9Var = this.b;
        switch (b) {
            case 0:
                ko9Var.H0();
                return;
            case 1:
                if (ko9Var.L0 != 0) {
                    ko9Var.b0.setVisibility(8);
                    return;
                }
                return;
            case 2:
                if (ko9Var.L0 != 1) {
                    ko9Var.i0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                if (ko9Var.L0 != 2) {
                    ko9Var.w0.setVisibility(8);
                    return;
                }
                return;
            case 4:
                ko9Var.o0();
                return;
            case 5:
                ko9Var.x0(2147483646, 0, true);
                dc7 dc7Var = ko9Var.P0;
                if (dc7Var != null) {
                    dc7Var.f(false);
                    ko9Var.P0 = null;
                    return;
                }
                return;
            default:
                ko9Var.x0(0, 0, false);
                dc7 dc7Var2 = ko9Var.P0;
                if (dc7Var2 != null) {
                    dc7Var2.f(true);
                    ko9Var.P0 = null;
                    return;
                }
                return;
        }
    }
}
