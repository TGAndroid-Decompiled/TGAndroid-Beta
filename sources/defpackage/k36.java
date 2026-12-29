package defpackage;
public final class k36 implements Runnable {
    public final byte a;
    public final l36 b;
    public final boolean c;
    public final boolean d;

    public k36(l36 l36Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = l36Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        l36 l36Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new k36(l36Var, z2, z, (byte) 1));
                return;
            default:
                l36Var.setJoinRequest(z2);
                l36Var.setJoinToSend(z);
                return;
        }
    }
}
