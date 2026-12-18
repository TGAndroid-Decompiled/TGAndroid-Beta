package defpackage;
public final class dn6 implements Runnable {
    public final byte a;
    public final on6 b;
    public final int c;

    public dn6(on6 on6Var, int i, byte b) {
        this.a = b;
        this.b = on6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        on6 on6Var = this.b;
        switch (b) {
            case 0:
                on6Var.P = false;
                on6Var.j(i);
                return;
            case 1:
                on6Var.P = false;
                on6Var.j(i);
                return;
            case 2:
                on6Var.Z0(i, null, true, null);
                return;
            default:
                on6Var.Z0(i, null, true, null);
                return;
        }
    }
}
