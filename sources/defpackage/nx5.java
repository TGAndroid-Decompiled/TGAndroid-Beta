package defpackage;
public final class nx5 implements Runnable {
    public final byte a;
    public final ox5 b;
    public final boolean c;
    public final boolean d;

    public nx5(ox5 ox5Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = ox5Var;
        this.c = z;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        ox5 ox5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new nx5(ox5Var, z2, z, (byte) 1));
                return;
            default:
                ox5Var.setJoinRequest(z2);
                ox5Var.setJoinToSend(z);
                return;
        }
    }
}
