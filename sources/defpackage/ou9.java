package defpackage;
public final class ou9 implements Runnable {
    public final byte a;
    public final tu9 b;

    public ou9(tu9 tu9Var, byte b) {
        this.a = b;
        this.b = tu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tu9 tu9Var = this.b;
        switch (b) {
            case 0:
                tu9Var.U0();
                return;
            default:
                tu9Var.g2.O(true);
                an.i3(new ou9(tu9Var, (byte) 0), 150L);
                return;
        }
    }
}
