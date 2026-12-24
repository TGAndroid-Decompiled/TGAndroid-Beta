package defpackage;
public final class li6 implements Runnable {
    public final byte a;
    public final wi6 b;
    public final int c;

    public li6(wi6 wi6Var, int i, byte b) {
        this.a = b;
        this.b = wi6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wi6 wi6Var = this.b;
        switch (b) {
            case 0:
                wi6Var.P = false;
                wi6Var.j(i);
                return;
            case 1:
                wi6Var.P = false;
                wi6Var.j(i);
                return;
            case 2:
                wi6Var.Z0(i, null, true, null);
                return;
            default:
                wi6Var.Z0(i, null, true, null);
                return;
        }
    }
}
