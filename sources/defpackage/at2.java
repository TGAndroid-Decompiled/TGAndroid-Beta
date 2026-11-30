package defpackage;
public final class at2 implements Runnable {
    public final byte a;
    public final cz6 b;
    public final by6 c;

    public at2(cz6 cz6Var, by6 by6Var, byte b) {
        this.a = b;
        this.b = cz6Var;
        this.c = by6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        by6 by6Var = this.c;
        cz6 cz6Var = this.b;
        switch (b) {
            case 0:
                if (!cz6Var.i()) {
                    if (cz6Var.x) {
                        if (!cz6.j(by6Var)) {
                            if (cz6Var.h(by6Var)) {
                                cz6Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    cz6Var.e.getClass();
                    return;
                }
                return;
            case 1:
                cz6Var.g.S(by6Var, Integer.MIN_VALUE, 1, w07.X(new wr6((byte) 27)));
                return;
            case 2:
                cz6Var.g.S(by6Var, Integer.MIN_VALUE, 9, w07.X(new l07((byte) 2)));
                return;
            case 3:
                cz6Var.g.S(by6Var, Integer.MIN_VALUE, 7, w07.X(new wr6((byte) 29)));
                return;
            case 4:
                cz6Var.g.S(by6Var, Integer.MIN_VALUE, 12, w07.X(new l07((byte) 1)));
                return;
            case 5:
                cz6Var.g.S(by6Var, Integer.MIN_VALUE, 11, w07.X(new wr6((byte) 28)));
                return;
            case 6:
                cz6Var.g.S(by6Var, Integer.MIN_VALUE, 3, w07.X(new l07((byte) 3)));
                return;
            case 7:
                cz6Var.g.S(by6Var, Integer.MIN_VALUE, 1, w07.X(new wr6((byte) 27)));
                return;
            case 8:
                cz6Var.g.Q(by6Var, Integer.MIN_VALUE);
                return;
            default:
                cz6Var.g.Q(by6Var, Integer.MIN_VALUE);
                return;
        }
    }
}
