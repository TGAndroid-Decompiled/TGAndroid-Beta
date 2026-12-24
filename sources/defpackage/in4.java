package defpackage;
public final class in4 implements Runnable {
    public final byte a;
    public final go4 b;

    public in4(go4 go4Var, byte b) {
        this.a = b;
        this.b = go4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        go4 go4Var = this.b;
        switch (b) {
            case 0:
                go4Var.x0();
                return;
            default:
                go4Var.w0();
                return;
        }
    }
}
