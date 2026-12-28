package defpackage;
public final class i36 implements Runnable {
    public final byte a;
    public final k36 b;
    public final boolean c;

    public i36(k36 k36Var, boolean z, byte b) {
        this.a = b;
        this.b = k36Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        k36 k36Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new i36(k36Var, z, (byte) 1));
                return;
            default:
                k36Var.setJoinRequest(z);
                return;
        }
    }
}
