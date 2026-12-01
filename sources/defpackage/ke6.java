package defpackage;
public final class ke6 implements Runnable {
    public final byte a;
    public final ve6 b;
    public final int c;

    public ke6(ve6 ve6Var, int i, byte b) {
        this.a = b;
        this.b = ve6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ve6 ve6Var = this.b;
        switch (b) {
            case 0:
                ve6Var.P = false;
                ve6Var.j(i);
                return;
            case 1:
                ve6Var.P = false;
                ve6Var.j(i);
                return;
            case 2:
                ve6Var.Z0(i, null, true, null);
                return;
            default:
                ve6Var.Z0(i, null, true, null);
                return;
        }
    }
}
