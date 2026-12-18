package defpackage;
public final class f86 implements Runnable {
    public final byte a;
    public final h86 b;
    public final boolean c;

    public f86(h86 h86Var, boolean z, byte b) {
        this.a = b;
        this.b = h86Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        h86 h86Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new f86(h86Var, z, (byte) 1));
                return;
            default:
                h86Var.setJoinRequest(z);
                return;
        }
    }
}
