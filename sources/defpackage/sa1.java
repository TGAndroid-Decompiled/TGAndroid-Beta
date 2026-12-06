package defpackage;
public final class sa1 implements Runnable {
    public final byte a;
    public final ua1 b;

    public sa1(ua1 ua1Var, byte b) {
        this.a = b;
        this.b = ua1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ua1 ua1Var = this.b;
        switch (b) {
            case 0:
                ua1Var.x = false;
                ua1Var.c();
                return;
            default:
                ua1Var.a.setVisibility(4);
                return;
        }
    }
}
