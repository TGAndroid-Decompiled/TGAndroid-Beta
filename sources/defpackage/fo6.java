package defpackage;
public final class fo6 implements Runnable {
    public final byte a;
    public final oo6 b;

    public fo6(oo6 oo6Var, byte b) {
        this.a = b;
        this.b = oo6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oo6 oo6Var = this.b;
        switch (b) {
            case 0:
                mo6 mo6Var = oo6Var.a;
                po6 po6Var = oo6Var.m0;
                mo6 mo6Var2 = oo6Var.b;
                if (mo6Var2 != null) {
                    if (po6Var.g0) {
                        mo6Var.clearFocus();
                        mo6Var2.clearFocus();
                    } else if (mo6Var.length() != 0) {
                        mo6Var2.requestFocus();
                        if (!oo6Var.c0) {
                            mo6Var2.setSelection(mo6Var2.length());
                        }
                        po6Var.d2(mo6Var2);
                    } else {
                        mo6Var.requestFocus();
                        po6Var.d2(mo6Var);
                    }
                }
                if (po6Var.J == 0) {
                    oo6Var.t();
                    return;
                }
                return;
            case 1:
                oo6Var.postDelayed(new fo6(oo6Var, (byte) 2), 200L);
                return;
            case 2:
                oo6Var.h(null);
                return;
            case 3:
                oo6Var.m0.d2(oo6Var.b);
                return;
            case 4:
                oo6Var.R = true;
                oo6Var.h(null);
                return;
            default:
                oo6Var.u(true);
                return;
        }
    }
}
