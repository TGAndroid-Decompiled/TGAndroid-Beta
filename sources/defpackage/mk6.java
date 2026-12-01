package defpackage;
public final class mk6 implements Runnable {
    public final byte a;
    public final xk6 b;

    public mk6(xk6 xk6Var, byte b) {
        this.a = b;
        this.b = xk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xk6 xk6Var = this.b;
        switch (b) {
            case 0:
                uk6 uk6Var = xk6Var.a;
                yk6 yk6Var = xk6Var.h0;
                uk6 uk6Var2 = xk6Var.b;
                if (uk6Var2 != null) {
                    if (yk6Var.d0) {
                        uk6Var.clearFocus();
                        uk6Var2.clearFocus();
                    } else if (uk6Var.length() != 0) {
                        uk6Var2.requestFocus();
                        if (!xk6Var.U) {
                            uk6Var2.setSelection(uk6Var2.length());
                        }
                        yk6Var.L1(uk6Var2);
                    } else {
                        uk6Var.requestFocus();
                        yk6Var.L1(uk6Var);
                    }
                }
                if (yk6Var.G == 0) {
                    xk6Var.s();
                    return;
                }
                return;
            case 1:
                xk6Var.postDelayed(new mk6(xk6Var, (byte) 2), 200L);
                return;
            case 2:
                xk6Var.h(null);
                return;
            case 3:
                xk6Var.t(true);
                return;
            default:
                xk6Var.h0.L1(xk6Var.b);
                return;
        }
    }
}
