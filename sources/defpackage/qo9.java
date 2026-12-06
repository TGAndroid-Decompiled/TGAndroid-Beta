package defpackage;
public final class qo9 implements Runnable {
    public final byte a;
    public final en9 b;
    public final int c;

    public qo9(en9 en9Var, int i, byte b) {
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
                en9Var.P();
                en9Var.setSelection(Math.max(0, Math.min(i, en9Var.length())));
                return;
            case 1:
                en9Var.P();
                en9Var.setSelection(Math.max(0, Math.min(i, en9Var.length())));
                return;
            case 2:
                en9Var.P();
                en9Var.setSelection(Math.max(0, Math.min(i, en9Var.length())));
                return;
            case 3:
                en9Var.P();
                en9Var.setSelection(Math.min(i, en9Var.length()));
                return;
            default:
                en9Var.P();
                en9Var.setSelection(Math.max(0, Math.min(i, en9Var.length())));
                return;
        }
    }
}
