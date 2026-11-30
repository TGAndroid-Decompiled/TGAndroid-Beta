package defpackage;
public final class o91 implements Runnable {
    public final byte a;
    public final q91 b;

    public o91(q91 q91Var, byte b) {
        this.a = b;
        this.b = q91Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q91 q91Var = this.b;
        switch (b) {
            case 0:
                q91Var.x = false;
                q91Var.c();
                return;
            default:
                q91Var.a.setVisibility(4);
                return;
        }
    }
}
