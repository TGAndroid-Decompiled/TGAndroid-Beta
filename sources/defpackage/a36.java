package defpackage;
public final class a36 implements Runnable {
    public final byte a;
    public final c36 b;
    public final boolean c;

    public a36(c36 c36Var, boolean z, byte b) {
        this.a = b;
        this.b = c36Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        c36 c36Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new a36(c36Var, z, (byte) 1));
                return;
            default:
                c36Var.setJoinRequest(z);
                return;
        }
    }
}
