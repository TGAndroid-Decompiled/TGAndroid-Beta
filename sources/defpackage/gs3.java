package defpackage;
public final class gs3 implements Runnable {
    public final byte a;
    public final ks3 b;
    public final int c;

    public gs3(ks3 ks3Var, int i, byte b) {
        this.a = b;
        this.b = ks3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ks3 ks3Var = this.b;
                ks3Var.postOnAnimation(new gs3(ks3Var, this.c, (byte) 1));
                return;
            default:
                ks3 ks3Var2 = this.b;
                int i = this.c;
                if (ks3Var2.e && !ks3Var2.r && i == ks3Var2.I) {
                    ks3Var2.y = true;
                    ks3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
