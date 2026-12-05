package defpackage;
public final class o28 implements Runnable {
    public final byte a;
    public final j38 b;
    public final gw9 c;

    public o28(j38 j38Var, gw9 gw9Var, byte b) {
        this.a = b;
        this.b = j38Var;
        this.c = gw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gw9 gw9Var = this.c;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.E0(gw9Var, true);
                return;
            default:
                j38Var.D0(gw9Var);
                return;
        }
    }
}
