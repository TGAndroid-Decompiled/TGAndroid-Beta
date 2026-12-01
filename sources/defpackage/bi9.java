package defpackage;
public final class bi9 implements Runnable {
    public final byte a;
    public final ei9 b;

    public bi9(ei9 ei9Var, byte b) {
        this.a = b;
        this.b = ei9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ei9 ei9Var = this.b;
        switch (b) {
            case 0:
                ei9Var.T0();
                return;
            default:
                ei9Var.Z1.O(true);
                gl.e3(new bi9(ei9Var, (byte) 0), 150L);
                return;
        }
    }
}
