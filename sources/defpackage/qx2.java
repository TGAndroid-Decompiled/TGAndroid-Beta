package defpackage;
public final class qx2 implements Runnable {
    public final byte a;
    public final ib7 b;
    public final ha7 c;

    public qx2(ib7 ib7Var, ha7 ha7Var, byte b) {
        this.a = b;
        this.b = ib7Var;
        this.c = ha7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ha7 ha7Var = this.c;
        ib7 ib7Var = this.b;
        switch (b) {
            case 0:
                if (!ib7Var.i()) {
                    if (ib7Var.x) {
                        if (!ib7.j(ha7Var)) {
                            if (ib7Var.h(ha7Var)) {
                                ib7Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    ib7Var.e.getClass();
                    return;
                }
                return;
            case 1:
                ib7Var.g.S(ha7Var, Integer.MIN_VALUE, 1, cd7.X(new oc7((byte) 12)));
                return;
            case 2:
                ib7Var.g.S(ha7Var, Integer.MIN_VALUE, 9, cd7.X(new oc7((byte) 17)));
                return;
            case 3:
                ib7Var.g.S(ha7Var, Integer.MIN_VALUE, 7, cd7.X(new oc7((byte) 14)));
                return;
            case 4:
                ib7Var.g.S(ha7Var, Integer.MIN_VALUE, 12, cd7.X(new oc7((byte) 16)));
                return;
            case 5:
                ib7Var.g.S(ha7Var, Integer.MIN_VALUE, 11, cd7.X(new oc7((byte) 13)));
                return;
            case 6:
                ib7Var.g.S(ha7Var, Integer.MIN_VALUE, 3, cd7.X(new oc7((byte) 18)));
                return;
            case 7:
                ib7Var.g.S(ha7Var, Integer.MIN_VALUE, 1, cd7.X(new oc7((byte) 12)));
                return;
            case 8:
                ib7Var.g.Q(ha7Var, Integer.MIN_VALUE);
                return;
            default:
                ib7Var.g.Q(ha7Var, Integer.MIN_VALUE);
                return;
        }
    }
}
