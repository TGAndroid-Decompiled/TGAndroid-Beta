package defpackage;
public final class bo3 implements Runnable {
    public final byte a;
    public final fo3 b;
    public final int c;

    public bo3(fo3 fo3Var, int i, byte b) {
        this.a = b;
        this.b = fo3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                fo3 fo3Var = this.b;
                fo3Var.postOnAnimation(new bo3(fo3Var, this.c, (byte) 1));
                return;
            default:
                fo3 fo3Var2 = this.b;
                int i = this.c;
                if (fo3Var2.e && !fo3Var2.r && i == fo3Var2.F) {
                    fo3Var2.y = true;
                    fo3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
