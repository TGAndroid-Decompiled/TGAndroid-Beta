package defpackage;
public final class nu6 implements Runnable {
    public final byte a;
    public final wu6 b;

    public nu6(wu6 wu6Var, byte b) {
        this.a = b;
        this.b = wu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wu6 wu6Var = this.b;
        switch (b) {
            case 0:
                uu6 uu6Var = wu6Var.a;
                xu6 xu6Var = wu6Var.m0;
                uu6 uu6Var2 = wu6Var.b;
                if (uu6Var2 != null) {
                    if (xu6Var.g0) {
                        uu6Var.clearFocus();
                        uu6Var2.clearFocus();
                    } else if (uu6Var.length() != 0) {
                        uu6Var2.requestFocus();
                        if (!wu6Var.c0) {
                            uu6Var2.setSelection(uu6Var2.length());
                        }
                        xu6Var.d2(uu6Var2);
                    } else {
                        uu6Var.requestFocus();
                        xu6Var.d2(uu6Var);
                    }
                }
                if (xu6Var.J == 0) {
                    wu6Var.s();
                    return;
                }
                return;
            case 1:
                wu6Var.postDelayed(new nu6(wu6Var, (byte) 2), 200L);
                return;
            case 2:
                wu6Var.h(null);
                return;
            case 3:
                wu6Var.m0.d2(wu6Var.b);
                return;
            case 4:
                wu6Var.R = true;
                wu6Var.h(null);
                return;
            default:
                wu6Var.t(true);
                return;
        }
    }
}
