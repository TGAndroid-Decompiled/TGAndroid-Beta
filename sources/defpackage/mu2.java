package defpackage;
public final class mu2 implements Runnable {
    public final byte a;
    public final v17 b;
    public final u07 c;

    public mu2(v17 v17Var, u07 u07Var, byte b) {
        this.a = b;
        this.b = v17Var;
        this.c = u07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u07 u07Var = this.c;
        v17 v17Var = this.b;
        switch (b) {
            case 0:
                if (!v17Var.i()) {
                    if (v17Var.x) {
                        if (!v17.j(u07Var)) {
                            if (v17Var.h(u07Var)) {
                                v17Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    v17Var.e.getClass();
                    return;
                }
                return;
            case 1:
                v17Var.g.S(u07Var, Integer.MIN_VALUE, 1, p37.X(new b37((byte) 7)));
                return;
            case 2:
                v17Var.g.S(u07Var, Integer.MIN_VALUE, 9, p37.X(new b37((byte) 12)));
                return;
            case 3:
                v17Var.g.S(u07Var, Integer.MIN_VALUE, 7, p37.X(new b37((byte) 9)));
                return;
            case 4:
                v17Var.g.S(u07Var, Integer.MIN_VALUE, 12, p37.X(new b37((byte) 11)));
                return;
            case 5:
                v17Var.g.S(u07Var, Integer.MIN_VALUE, 11, p37.X(new b37((byte) 8)));
                return;
            case 6:
                v17Var.g.S(u07Var, Integer.MIN_VALUE, 3, p37.X(new b37((byte) 13)));
                return;
            case 7:
                v17Var.g.S(u07Var, Integer.MIN_VALUE, 1, p37.X(new b37((byte) 7)));
                return;
            case 8:
                v17Var.g.Q(u07Var, Integer.MIN_VALUE);
                return;
            default:
                v17Var.g.Q(u07Var, Integer.MIN_VALUE);
                return;
        }
    }
}
