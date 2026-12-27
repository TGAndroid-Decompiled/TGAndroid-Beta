package defpackage;
public final class g96 implements Runnable {
    public final byte a;
    public final h96 b;
    public final boolean c;
    public final boolean d;

    public g96(h96 h96Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = h96Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        h96 h96Var = this.b;
        switch (b) {
            case 0:
                an.h3(new g96(h96Var, z2, z, (byte) 1));
                return;
            default:
                h96Var.setJoinRequest(z2);
                h96Var.setJoinToSend(z);
                return;
        }
    }
}
