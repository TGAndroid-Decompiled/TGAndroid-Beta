package defpackage;
public final class kn0 implements Runnable {
    public final byte a;
    public final on0 b;

    public kn0(on0 on0Var, byte b) {
        this.a = b;
        this.b = on0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        on0 on0Var = this.b;
        switch (b) {
            case 0:
                on0Var.dismiss();
                return;
            default:
                on0Var.onBackPressed();
                return;
        }
    }
}
