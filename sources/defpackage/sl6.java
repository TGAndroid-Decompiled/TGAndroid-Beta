package defpackage;
public final class sl6 implements Runnable {
    public final byte a;
    public final cm6 b;

    public sl6(cm6 cm6Var, byte b) {
        this.a = b;
        this.b = cm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cm6 cm6Var = this.b;
        switch (b) {
            case 0:
                zl6 zl6Var = cm6Var.a;
                dm6 dm6Var = cm6Var.h0;
                zl6 zl6Var2 = cm6Var.b;
                if (zl6Var2 != null) {
                    if (dm6Var.d0) {
                        zl6Var.clearFocus();
                        zl6Var2.clearFocus();
                    } else if (zl6Var.length() != 0) {
                        zl6Var2.requestFocus();
                        if (!cm6Var.U) {
                            zl6Var2.setSelection(zl6Var2.length());
                        }
                        dm6Var.M1(zl6Var2);
                    } else {
                        zl6Var.requestFocus();
                        dm6Var.M1(zl6Var);
                    }
                }
                if (dm6Var.G == 0) {
                    cm6Var.s();
                    return;
                }
                return;
            case 1:
                cm6Var.postDelayed(new sl6(cm6Var, (byte) 2), 200L);
                return;
            case 2:
                cm6Var.h(null);
                return;
            case 3:
                cm6Var.t(true);
                return;
            default:
                cm6Var.h0.M1(cm6Var.b);
                return;
        }
    }
}
