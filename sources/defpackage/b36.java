package defpackage;
public final class b36 implements Runnable {
    public final byte a;
    public final c36 b;
    public final boolean c;
    public final boolean d;

    public b36(c36 c36Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = c36Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        c36 c36Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new b36(c36Var, z2, z, (byte) 1));
                return;
            default:
                c36Var.setJoinRequest(z2);
                c36Var.setJoinToSend(z);
                return;
        }
    }
}
