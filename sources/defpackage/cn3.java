package defpackage;
public final class cn3 implements Runnable {
    public final byte a;
    public final gn3 b;
    public final int c;

    public cn3(gn3 gn3Var, int i, byte b) {
        this.a = b;
        this.b = gn3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gn3 gn3Var = this.b;
                gn3Var.postOnAnimation(new cn3(gn3Var, this.c, (byte) 1));
                return;
            default:
                gn3 gn3Var2 = this.b;
                int i = this.c;
                if (gn3Var2.e && !gn3Var2.r && i == gn3Var2.F) {
                    gn3Var2.y = true;
                    gn3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
