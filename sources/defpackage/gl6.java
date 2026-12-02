package defpackage;
public final class gl6 implements Runnable {
    public final byte a;
    public final rl6 b;

    public gl6(rl6 rl6Var, byte b) {
        this.a = b;
        this.b = rl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rl6 rl6Var = this.b;
        switch (b) {
            case 0:
                ol6 ol6Var = rl6Var.a;
                sl6 sl6Var = rl6Var.h0;
                ol6 ol6Var2 = rl6Var.b;
                if (ol6Var2 != null) {
                    if (sl6Var.d0) {
                        ol6Var.clearFocus();
                        ol6Var2.clearFocus();
                    } else if (ol6Var.length() != 0) {
                        ol6Var2.requestFocus();
                        if (!rl6Var.U) {
                            ol6Var2.setSelection(ol6Var2.length());
                        }
                        sl6Var.M1(ol6Var2);
                    } else {
                        ol6Var.requestFocus();
                        sl6Var.M1(ol6Var);
                    }
                }
                if (sl6Var.G == 0) {
                    rl6Var.s();
                    return;
                }
                return;
            case 1:
                rl6Var.postDelayed(new gl6(rl6Var, (byte) 2), 200L);
                return;
            case 2:
                rl6Var.h(null);
                return;
            case 3:
                rl6Var.t(true);
                return;
            default:
                rl6Var.h0.M1(rl6Var.b);
                return;
        }
    }
}
