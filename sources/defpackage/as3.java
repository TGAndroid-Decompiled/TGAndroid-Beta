package defpackage;
public final class as3 implements Runnable {
    public final byte a;
    public final es3 b;
    public final int c;

    public as3(es3 es3Var, int i, byte b) {
        this.a = b;
        this.b = es3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                es3 es3Var = this.b;
                es3Var.postOnAnimation(new as3(es3Var, this.c, (byte) 1));
                return;
            default:
                es3 es3Var2 = this.b;
                int i = this.c;
                if (es3Var2.e && !es3Var2.r && i == es3Var2.I) {
                    es3Var2.y = true;
                    es3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
