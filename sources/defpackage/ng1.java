package defpackage;
public final class ng1 implements oyc {
    public final byte a;
    public final k85 b;

    public ng1(k85 k85Var, byte b) {
        this.a = b;
        this.b = k85Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k85 k85Var = this.b;
        switch (b) {
            case 0:
                k85Var.flush();
                return;
            default:
                k85Var.b();
                return;
        }
    }
}
