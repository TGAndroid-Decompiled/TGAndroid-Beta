package defpackage;
public final class ap6 implements Runnable {
    public final byte a;
    public final jp6 b;

    public ap6(jp6 jp6Var, byte b) {
        this.a = b;
        this.b = jp6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                hp6 hp6Var = jp6Var.a;
                kp6 kp6Var = jp6Var.m0;
                hp6 hp6Var2 = jp6Var.b;
                if (hp6Var2 != null) {
                    if (kp6Var.g0) {
                        hp6Var.clearFocus();
                        hp6Var2.clearFocus();
                    } else if (hp6Var.length() != 0) {
                        hp6Var2.requestFocus();
                        if (!jp6Var.c0) {
                            hp6Var2.setSelection(hp6Var2.length());
                        }
                        kp6Var.d2(hp6Var2);
                    } else {
                        hp6Var.requestFocus();
                        kp6Var.d2(hp6Var);
                    }
                }
                if (kp6Var.J == 0) {
                    jp6Var.t();
                    return;
                }
                return;
            case 1:
                jp6Var.postDelayed(new ap6(jp6Var, (byte) 2), 200L);
                return;
            case 2:
                jp6Var.h(null);
                return;
            case 3:
                jp6Var.m0.d2(jp6Var.b);
                return;
            case 4:
                jp6Var.R = true;
                jp6Var.h(null);
                return;
            default:
                jp6Var.u(true);
                return;
        }
    }
}
