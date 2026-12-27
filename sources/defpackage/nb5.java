package defpackage;
public final class nb5 implements Runnable {
    public final byte a;
    public final l54 b;
    public final int c;

    public nb5(l54 l54Var, int i, byte b) {
        this.a = b;
        this.b = l54Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        l54 l54Var = this.b;
        switch (b) {
            case 0:
                l97 l97Var = ((pb5) ((t63) l54Var.f).d).d;
                if (l97Var != null) {
                    l97Var.j(i);
                    return;
                }
                return;
            default:
                l97 l97Var2 = ((pb5) ((t63) l54Var.f).d).d;
                if (l97Var2 != null) {
                    l97Var2.k(i);
                    return;
                }
                return;
        }
    }
}
