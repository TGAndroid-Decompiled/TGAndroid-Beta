package defpackage;
public final class j36 implements Runnable {
    public final byte a;
    public final l36 b;
    public final boolean c;

    public j36(l36 l36Var, boolean z, byte b) {
        this.a = b;
        this.b = l36Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        l36 l36Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new j36(l36Var, z, (byte) 1));
                return;
            default:
                l36Var.setJoinRequest(z);
                return;
        }
    }
}
