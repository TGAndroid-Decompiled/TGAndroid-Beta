package defpackage;
public final class tu6 implements Runnable {
    public final byte a;
    public final dv6 b;

    public tu6(dv6 dv6Var, byte b) {
        this.a = b;
        this.b = dv6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dv6 dv6Var = this.b;
        switch (b) {
            case 0:
                bv6 bv6Var = dv6Var.a;
                ev6 ev6Var = dv6Var.m0;
                bv6 bv6Var2 = dv6Var.b;
                if (bv6Var2 != null) {
                    if (ev6Var.g0) {
                        bv6Var.clearFocus();
                        bv6Var2.clearFocus();
                    } else if (bv6Var.length() != 0) {
                        bv6Var2.requestFocus();
                        if (!dv6Var.c0) {
                            bv6Var2.setSelection(bv6Var2.length());
                        }
                        ev6Var.d2(bv6Var2);
                    } else {
                        bv6Var.requestFocus();
                        ev6Var.d2(bv6Var);
                    }
                }
                if (ev6Var.J == 0) {
                    dv6Var.s();
                    return;
                }
                return;
            case 1:
                dv6Var.postDelayed(new tu6(dv6Var, (byte) 2), 200L);
                return;
            case 2:
                dv6Var.h(null);
                return;
            case 3:
                dv6Var.m0.d2(dv6Var.b);
                return;
            case 4:
                dv6Var.R = true;
                dv6Var.h(null);
                return;
            default:
                dv6Var.t(true);
                return;
        }
    }
}
