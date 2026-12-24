package defpackage;
public final class m36 implements Runnable {
    public final byte a;
    public final n36 b;
    public final boolean c;
    public final boolean d;

    public m36(n36 n36Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = n36Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        n36 n36Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new m36(n36Var, z2, z, (byte) 1));
                return;
            default:
                n36Var.setJoinRequest(z2);
                n36Var.setJoinToSend(z);
                return;
        }
    }
}
