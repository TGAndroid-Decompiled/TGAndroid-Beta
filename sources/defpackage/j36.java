package defpackage;
public final class j36 implements Runnable {
    public final byte a;
    public final k36 b;
    public final boolean c;
    public final boolean d;

    public j36(k36 k36Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = k36Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        k36 k36Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new j36(k36Var, z2, z, (byte) 1));
                return;
            default:
                k36Var.setJoinRequest(z2);
                k36Var.setJoinToSend(z);
                return;
        }
    }
}
