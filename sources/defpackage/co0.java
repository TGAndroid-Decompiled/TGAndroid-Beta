package defpackage;
public final class co0 implements Runnable {
    public final byte a;
    public final go0 b;

    public co0(go0 go0Var, byte b) {
        this.a = b;
        this.b = go0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        go0 go0Var = this.b;
        switch (b) {
            case 0:
                go0Var.dismiss();
                return;
            default:
                go0Var.onBackPressed();
                return;
        }
    }
}
