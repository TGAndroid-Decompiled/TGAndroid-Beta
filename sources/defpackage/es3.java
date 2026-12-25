package defpackage;
public final class es3 implements Runnable {
    public final byte a;
    public final is3 b;
    public final int c;

    public es3(is3 is3Var, int i, byte b) {
        this.a = b;
        this.b = is3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                is3 is3Var = this.b;
                is3Var.postOnAnimation(new es3(is3Var, this.c, (byte) 1));
                return;
            default:
                is3 is3Var2 = this.b;
                int i = this.c;
                if (is3Var2.e && !is3Var2.r && i == is3Var2.I) {
                    is3Var2.y = true;
                    is3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
