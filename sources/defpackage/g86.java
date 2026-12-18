package defpackage;
public final class g86 implements Runnable {
    public final byte a;
    public final h86 b;
    public final boolean c;
    public final boolean d;

    public g86(h86 h86Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = h86Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        h86 h86Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new g86(h86Var, z2, z, (byte) 1));
                return;
            default:
                h86Var.setJoinRequest(z2);
                h86Var.setJoinToSend(z);
                return;
        }
    }
}
