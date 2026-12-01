package defpackage;
public final class an3 implements Runnable {
    public final byte a;
    public final en3 b;
    public final int c;

    public an3(en3 en3Var, int i, byte b) {
        this.a = b;
        this.b = en3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                en3 en3Var = this.b;
                en3Var.postOnAnimation(new an3(en3Var, this.c, (byte) 1));
                return;
            default:
                en3 en3Var2 = this.b;
                int i = this.c;
                if (en3Var2.e && !en3Var2.r && i == en3Var2.F) {
                    en3Var2.y = true;
                    en3Var2.requestRender();
                    return;
                }
                return;
        }
    }
}
