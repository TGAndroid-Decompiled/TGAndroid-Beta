package defpackage;
public final class hl6 implements Runnable {
    public final byte a;
    public final sl6 b;

    public hl6(sl6 sl6Var, byte b) {
        this.a = b;
        this.b = sl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sl6 sl6Var = this.b;
        switch (b) {
            case 0:
                pl6 pl6Var = sl6Var.a;
                tl6 tl6Var = sl6Var.h0;
                pl6 pl6Var2 = sl6Var.b;
                if (pl6Var2 != null) {
                    if (tl6Var.d0) {
                        pl6Var.clearFocus();
                        pl6Var2.clearFocus();
                    } else if (pl6Var.length() != 0) {
                        pl6Var2.requestFocus();
                        if (!sl6Var.U) {
                            pl6Var2.setSelection(pl6Var2.length());
                        }
                        tl6Var.M1(pl6Var2);
                    } else {
                        pl6Var.requestFocus();
                        tl6Var.M1(pl6Var);
                    }
                }
                if (tl6Var.G == 0) {
                    sl6Var.s();
                    return;
                }
                return;
            case 1:
                sl6Var.postDelayed(new hl6(sl6Var, (byte) 2), 200L);
                return;
            case 2:
                sl6Var.h(null);
                return;
            case 3:
                sl6Var.t(true);
                return;
            default:
                sl6Var.h0.M1(sl6Var.b);
                return;
        }
    }
}
