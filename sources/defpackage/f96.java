package defpackage;
public final class f96 implements Runnable {
    public final byte a;
    public final h96 b;
    public final boolean c;

    public f96(h96 h96Var, boolean z, byte b) {
        this.a = b;
        this.b = h96Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        h96 h96Var = this.b;
        switch (b) {
            case 0:
                an.h3(new f96(h96Var, z, (byte) 1));
                return;
            default:
                h96Var.setJoinRequest(z);
                return;
        }
    }
}
