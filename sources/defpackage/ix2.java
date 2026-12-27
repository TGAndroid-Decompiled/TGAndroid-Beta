package defpackage;
public final class ix2 implements Runnable {
    public final byte a;
    public final ab7 b;
    public final z97 c;

    public ix2(ab7 ab7Var, z97 z97Var, byte b) {
        this.a = b;
        this.b = ab7Var;
        this.c = z97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z97 z97Var = this.c;
        ab7 ab7Var = this.b;
        switch (b) {
            case 0:
                if (!ab7Var.i()) {
                    if (ab7Var.x) {
                        if (!ab7.j(z97Var)) {
                            if (ab7Var.h(z97Var)) {
                                ab7Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    ab7Var.e.getClass();
                    return;
                }
                return;
            case 1:
                ab7Var.g.S(z97Var, Integer.MIN_VALUE, 1, uc7.X(new gc7((byte) 12)));
                return;
            case 2:
                ab7Var.g.S(z97Var, Integer.MIN_VALUE, 9, uc7.X(new gc7((byte) 17)));
                return;
            case 3:
                ab7Var.g.S(z97Var, Integer.MIN_VALUE, 7, uc7.X(new gc7((byte) 14)));
                return;
            case 4:
                ab7Var.g.S(z97Var, Integer.MIN_VALUE, 12, uc7.X(new gc7((byte) 16)));
                return;
            case 5:
                ab7Var.g.S(z97Var, Integer.MIN_VALUE, 11, uc7.X(new gc7((byte) 13)));
                return;
            case 6:
                ab7Var.g.S(z97Var, Integer.MIN_VALUE, 3, uc7.X(new gc7((byte) 18)));
                return;
            case 7:
                ab7Var.g.S(z97Var, Integer.MIN_VALUE, 1, uc7.X(new gc7((byte) 12)));
                return;
            case 8:
                ab7Var.g.Q(z97Var, Integer.MIN_VALUE);
                return;
            default:
                ab7Var.g.Q(z97Var, Integer.MIN_VALUE);
                return;
        }
    }
}
