package defpackage;
public final class cp9 implements Runnable {
    public final byte a;
    public final pn9 b;
    public final int c;

    public cp9(pn9 pn9Var, int i, byte b) {
        this.a = b;
        this.b = pn9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pn9 pn9Var = this.b;
        switch (b) {
            case 0:
                pn9Var.P();
                pn9Var.setSelection(Math.max(0, Math.min(i, pn9Var.length())));
                return;
            case 1:
                pn9Var.P();
                pn9Var.setSelection(Math.max(0, Math.min(i, pn9Var.length())));
                return;
            case 2:
                pn9Var.P();
                pn9Var.setSelection(Math.max(0, Math.min(i, pn9Var.length())));
                return;
            case 3:
                pn9Var.P();
                pn9Var.setSelection(Math.min(i, pn9Var.length()));
                return;
            default:
                pn9Var.P();
                pn9Var.setSelection(Math.max(0, Math.min(i, pn9Var.length())));
                return;
        }
    }
}
