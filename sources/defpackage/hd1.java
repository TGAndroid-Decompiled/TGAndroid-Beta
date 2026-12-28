package defpackage;
public final class hd1 implements Runnable {
    public final byte a;
    public final id1 b;
    public final boolean c;

    public hd1(id1 id1Var, boolean z, byte b) {
        this.a = b;
        this.b = id1Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        id1 id1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    id1Var.Y0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    id1Var.c1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
