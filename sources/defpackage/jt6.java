package defpackage;
public final class jt6 implements Runnable {
    public final byte a;
    public final tt6 b;

    public jt6(tt6 tt6Var, byte b) {
        this.a = b;
        this.b = tt6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tt6 tt6Var = this.b;
        switch (b) {
            case 0:
                rt6 rt6Var = tt6Var.a;
                ut6 ut6Var = tt6Var.k0;
                rt6 rt6Var2 = tt6Var.b;
                if (rt6Var2 != null) {
                    if (ut6Var.g0) {
                        rt6Var.clearFocus();
                        rt6Var2.clearFocus();
                    } else if (rt6Var.length() != 0) {
                        rt6Var2.requestFocus();
                        if (!tt6Var.a0) {
                            rt6Var2.setSelection(rt6Var2.length());
                        }
                        ut6Var.V1(rt6Var2);
                    } else {
                        rt6Var.requestFocus();
                        ut6Var.V1(rt6Var);
                    }
                }
                if (ut6Var.J == 0) {
                    tt6Var.s();
                    return;
                }
                return;
            case 1:
                tt6Var.postDelayed(new jt6(tt6Var, (byte) 2), 200L);
                return;
            case 2:
                tt6Var.h(null);
                return;
            case 3:
                tt6Var.t(true);
                return;
            default:
                tt6Var.k0.V1(tt6Var.b);
                return;
        }
    }
}
