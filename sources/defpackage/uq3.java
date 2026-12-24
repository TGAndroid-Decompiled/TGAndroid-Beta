package defpackage;
public final class uq3 implements Runnable {
    public final byte a;
    public final yq3 b;

    public uq3(yq3 yq3Var, byte b) {
        this.a = b;
        this.b = yq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yq3 yq3Var = this.b;
        switch (b) {
            case 0:
                yq3Var.X(false);
                return;
            default:
                yq3Var.O(true);
                return;
        }
    }
}
