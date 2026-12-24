package defpackage;
public final class uu9 implements Runnable {
    public final byte a;
    public final yu9 b;

    public uu9(yu9 yu9Var, byte b) {
        this.a = b;
        this.b = yu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yu9 yu9Var = this.b;
        switch (b) {
            case 0:
                yu9Var.U0();
                return;
            default:
                yu9Var.g2.O(true);
                cn.h3(new uu9(yu9Var, (byte) 0), 150L);
                return;
        }
    }
}
