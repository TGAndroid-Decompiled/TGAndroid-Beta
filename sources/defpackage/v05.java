package defpackage;
public final class v05 implements Runnable {
    public final byte a;
    public final xy3 b;
    public final int c;

    public v05(xy3 xy3Var, int i, byte b) {
        this.a = b;
        this.b = xy3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xy3 xy3Var = this.b;
        switch (b) {
            case 0:
                nx6 nx6Var = ((x05) ((zm3) xy3Var.f).d).d;
                if (nx6Var != null) {
                    nx6Var.j(i);
                    return;
                }
                return;
            default:
                nx6 nx6Var2 = ((x05) ((zm3) xy3Var.f).d).d;
                if (nx6Var2 != null) {
                    nx6Var2.k(i);
                    return;
                }
                return;
        }
    }
}
