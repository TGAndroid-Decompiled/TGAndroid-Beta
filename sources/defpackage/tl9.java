package defpackage;
public final class tl9 implements Runnable {
    public final byte a;
    public final en9 b;
    public final int c;

    public tl9(en9 en9Var, int i, byte b) {
        this.a = b;
        this.b = en9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        en9 en9Var = this.b;
        switch (b) {
            case 0:
                en9Var.k4(i);
                return;
            case 1:
                en9Var.j4(i);
                return;
            case 2:
                en9Var.l4(i);
                return;
            default:
                en9Var.scrollBy(0, i);
                return;
        }
    }
}
