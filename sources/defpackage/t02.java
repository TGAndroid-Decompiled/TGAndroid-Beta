package defpackage;
public final class t02 implements Runnable {
    public final byte a;
    public final j22 b;
    public final boolean c;

    public t02(j22 j22Var, boolean z, byte b) {
        this.a = b;
        this.b = j22Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    j22Var.C0.setVisibility(8);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    j22Var.E0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (z) {
                    j22Var.B2.setVisibility(4);
                    return;
                } else {
                    j22Var.getClass();
                    return;
                }
        }
    }
}
