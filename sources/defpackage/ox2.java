package defpackage;
public final class ox2 implements Runnable {
    public final byte a;
    public final ta7 b;
    public final s97 c;

    public ox2(ta7 ta7Var, s97 s97Var, byte b) {
        this.a = b;
        this.b = ta7Var;
        this.c = s97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s97 s97Var = this.c;
        ta7 ta7Var = this.b;
        switch (b) {
            case 0:
                if (!ta7Var.i()) {
                    if (ta7Var.x) {
                        if (!ta7.j(s97Var)) {
                            if (ta7Var.h(s97Var)) {
                                ta7Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    ta7Var.e.getClass();
                    return;
                }
                return;
            case 1:
                ta7Var.g.S(s97Var, Integer.MIN_VALUE, 1, nc7.X(new zb7((byte) 12)));
                return;
            case 2:
                ta7Var.g.S(s97Var, Integer.MIN_VALUE, 9, nc7.X(new zb7((byte) 17)));
                return;
            case 3:
                ta7Var.g.S(s97Var, Integer.MIN_VALUE, 7, nc7.X(new zb7((byte) 14)));
                return;
            case 4:
                ta7Var.g.S(s97Var, Integer.MIN_VALUE, 12, nc7.X(new zb7((byte) 16)));
                return;
            case 5:
                ta7Var.g.S(s97Var, Integer.MIN_VALUE, 11, nc7.X(new zb7((byte) 13)));
                return;
            case 6:
                ta7Var.g.S(s97Var, Integer.MIN_VALUE, 3, nc7.X(new zb7((byte) 18)));
                return;
            case 7:
                ta7Var.g.S(s97Var, Integer.MIN_VALUE, 1, nc7.X(new zb7((byte) 12)));
                return;
            case 8:
                ta7Var.g.Q(s97Var, Integer.MIN_VALUE);
                return;
            default:
                ta7Var.g.Q(s97Var, Integer.MIN_VALUE);
                return;
        }
    }
}
