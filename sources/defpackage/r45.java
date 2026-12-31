package defpackage;
public final class r45 implements Runnable {
    public final byte a;
    public final o04 b;
    public final int c;

    public r45(o04 o04Var, int i, byte b) {
        this.a = b;
        this.b = o04Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o04 o04Var = this.b;
        switch (b) {
            case 0:
                xz6 xz6Var = ((t45) ((oh2) o04Var.f).d).d;
                if (xz6Var != null) {
                    xz6Var.j(i);
                    return;
                }
                return;
            default:
                xz6 xz6Var2 = ((t45) ((oh2) o04Var.f).d).d;
                if (xz6Var2 != null) {
                    xz6Var2.k(i);
                    return;
                }
                return;
        }
    }
}
