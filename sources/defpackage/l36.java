package defpackage;
public final class l36 implements Runnable {
    public final byte a;
    public final n36 b;
    public final boolean c;

    public l36(n36 n36Var, boolean z, byte b) {
        this.a = b;
        this.b = n36Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        n36 n36Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new l36(n36Var, z, (byte) 1));
                return;
            default:
                n36Var.setJoinRequest(z);
                return;
        }
    }
}
