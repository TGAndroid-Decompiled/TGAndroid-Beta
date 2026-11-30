package defpackage;
public final class hm3 implements Runnable {
    public final byte a;
    public final lm3 b;
    public final int c;

    public hm3(lm3 lm3Var, int i, byte b) {
        this.a = b;
        this.b = lm3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                lm3 lm3Var = this.b;
                lm3Var.postOnAnimation(new hm3(lm3Var, this.c, (byte) 1));
                return;
            default:
                lm3 lm3Var2 = this.b;
                int i = this.c;
                if (lm3Var2.e && !lm3Var2.r && i == lm3Var2.F) {
                    lm3Var2.y = true;
                    lm3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
