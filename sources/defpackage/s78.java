package defpackage;
public final class s78 implements Runnable {
    public final byte a;
    public final v78 b;

    public s78(v78 v78Var, byte b) {
        this.a = b;
        this.b = v78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v78 v78Var = this.b;
        switch (b) {
            case 0:
                v78Var.c = null;
                hm8 hm8Var = v78Var.a;
                if (hm8Var != null) {
                    hm8Var.A2();
                    return;
                }
                return;
            default:
                v78Var.b();
                return;
        }
    }
}
