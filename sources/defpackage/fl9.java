package defpackage;
public final class fl9 implements Runnable {
    public final byte a;
    public final il9 b;

    public fl9(il9 il9Var, byte b) {
        this.a = b;
        this.b = il9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        il9 il9Var = this.b;
        switch (b) {
            case 0:
                il9Var.T0();
                return;
            default:
                il9Var.Z1.O(true);
                bm.g3(new fl9(il9Var, (byte) 0), 150L);
                return;
        }
    }
}
