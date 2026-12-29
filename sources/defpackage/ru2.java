package defpackage;
public final class ru2 implements Runnable {
    public final byte a;
    public final l57 b;
    public final j47 c;

    public ru2(l57 l57Var, j47 j47Var, byte b) {
        this.a = b;
        this.b = l57Var;
        this.c = j47Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j47 j47Var = this.c;
        l57 l57Var = this.b;
        switch (b) {
            case 0:
                if (!l57Var.i()) {
                    if (l57Var.x) {
                        if (!l57.j(j47Var)) {
                            if (l57Var.h(j47Var)) {
                                l57Var.x = false;
                            }
                        } else {
                            return;
                        }
                    }
                    l57Var.e.getClass();
                    return;
                }
                return;
            case 1:
                l57Var.g.S(j47Var, Integer.MIN_VALUE, 1, f77.X(new r67((byte) 12)));
                return;
            case 2:
                l57Var.g.S(j47Var, Integer.MIN_VALUE, 9, f77.X(new r67((byte) 17)));
                return;
            case 3:
                l57Var.g.S(j47Var, Integer.MIN_VALUE, 7, f77.X(new r67((byte) 14)));
                return;
            case 4:
                l57Var.g.S(j47Var, Integer.MIN_VALUE, 12, f77.X(new r67((byte) 16)));
                return;
            case 5:
                l57Var.g.S(j47Var, Integer.MIN_VALUE, 11, f77.X(new r67((byte) 13)));
                return;
            case 6:
                l57Var.g.S(j47Var, Integer.MIN_VALUE, 3, f77.X(new r67((byte) 18)));
                return;
            case 7:
                l57Var.g.S(j47Var, Integer.MIN_VALUE, 1, f77.X(new r67((byte) 12)));
                return;
            case 8:
                l57Var.g.Q(j47Var, Integer.MIN_VALUE);
                return;
            default:
                l57Var.g.Q(j47Var, Integer.MIN_VALUE);
                return;
        }
    }
}
