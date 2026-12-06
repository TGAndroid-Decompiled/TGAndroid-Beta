package defpackage;
public final class ru2 implements Runnable {
    public final byte a;
    public final m27 b;
    public final l17 c;

    public ru2(m27 m27Var, l17 l17Var, byte b) {
        this.a = b;
        this.b = m27Var;
        this.c = l17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l17 l17Var = this.c;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                if (!m27Var.i()) {
                    if (m27Var.x) {
                        if (!m27.j(l17Var)) {
                            if (m27Var.h(l17Var)) {
                                m27Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    m27Var.e.getClass();
                    return;
                }
                return;
            case 1:
                m27Var.g.S(l17Var, Integer.MIN_VALUE, 1, g47.X(new s37((byte) 7)));
                return;
            case 2:
                m27Var.g.S(l17Var, Integer.MIN_VALUE, 9, g47.X(new s37((byte) 12)));
                return;
            case 3:
                m27Var.g.S(l17Var, Integer.MIN_VALUE, 7, g47.X(new s37((byte) 9)));
                return;
            case 4:
                m27Var.g.S(l17Var, Integer.MIN_VALUE, 12, g47.X(new s37((byte) 11)));
                return;
            case 5:
                m27Var.g.S(l17Var, Integer.MIN_VALUE, 11, g47.X(new s37((byte) 8)));
                return;
            case 6:
                m27Var.g.S(l17Var, Integer.MIN_VALUE, 3, g47.X(new s37((byte) 13)));
                return;
            case 7:
                m27Var.g.S(l17Var, Integer.MIN_VALUE, 1, g47.X(new s37((byte) 7)));
                return;
            case 8:
                m27Var.g.Q(l17Var, Integer.MIN_VALUE);
                return;
            default:
                m27Var.g.Q(l17Var, Integer.MIN_VALUE);
                return;
        }
    }
}
