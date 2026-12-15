package defpackage;
public final class uh6 implements Runnable {
    public final byte a;
    public final fi6 b;
    public final int c;

    public uh6(fi6 fi6Var, int i, byte b) {
        this.a = b;
        this.b = fi6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fi6 fi6Var = this.b;
        switch (b) {
            case 0:
                fi6Var.P = false;
                fi6Var.j(i);
                return;
            case 1:
                fi6Var.P = false;
                fi6Var.j(i);
                return;
            case 2:
                fi6Var.Z0(i, null, true, null);
                return;
            default:
                fi6Var.Z0(i, null, true, null);
                return;
        }
    }
}
