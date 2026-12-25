package defpackage;
public final class qu6 implements Runnable {
    public final byte a;
    public final av6 b;

    public qu6(av6 av6Var, byte b) {
        this.a = b;
        this.b = av6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        av6 av6Var = this.b;
        switch (b) {
            case 0:
                yu6 yu6Var = av6Var.a;
                bv6 bv6Var = av6Var.m0;
                yu6 yu6Var2 = av6Var.b;
                if (yu6Var2 != null) {
                    if (bv6Var.g0) {
                        yu6Var.clearFocus();
                        yu6Var2.clearFocus();
                    } else if (yu6Var.length() != 0) {
                        yu6Var2.requestFocus();
                        if (!av6Var.c0) {
                            yu6Var2.setSelection(yu6Var2.length());
                        }
                        bv6Var.d2(yu6Var2);
                    } else {
                        yu6Var.requestFocus();
                        bv6Var.d2(yu6Var);
                    }
                }
                if (bv6Var.J == 0) {
                    av6Var.s();
                    return;
                }
                return;
            case 1:
                av6Var.postDelayed(new qu6(av6Var, (byte) 2), 200L);
                return;
            case 2:
                av6Var.h(null);
                return;
            case 3:
                av6Var.m0.d2(av6Var.b);
                return;
            case 4:
                av6Var.R = true;
                av6Var.h(null);
                return;
            default:
                av6Var.t(true);
                return;
        }
    }
}
