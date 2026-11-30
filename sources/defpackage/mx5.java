package defpackage;
public final class mx5 implements Runnable {
    public final byte a;
    public final ox5 b;
    public final boolean c;

    public mx5(ox5 ox5Var, boolean z, byte b) {
        this.a = b;
        this.b = ox5Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ox5 ox5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new mx5(ox5Var, z, (byte) 1));
                return;
            default:
                ox5Var.setJoinRequest(z);
                return;
        }
    }
}
