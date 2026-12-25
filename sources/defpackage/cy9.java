package defpackage;
public final class cy9 implements Runnable {
    public final byte a;
    public final pw9 b;
    public final int c;

    public cy9(pw9 pw9Var, int i, byte b) {
        this.a = b;
        this.b = pw9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        pw9 pw9Var = this.b;
        switch (b) {
            case 0:
                pw9Var.P();
                pw9Var.setSelection(Math.max(0, Math.min(i, pw9Var.length())));
                return;
            case 1:
                pw9Var.P();
                pw9Var.setSelection(Math.max(0, Math.min(i, pw9Var.length())));
                return;
            case 2:
                pw9Var.P();
                pw9Var.setSelection(Math.max(0, Math.min(i, pw9Var.length())));
                return;
            case 3:
                pw9Var.P();
                pw9Var.setSelection(Math.min(i, pw9Var.length()));
                return;
            default:
                pw9Var.P();
                pw9Var.setSelection(Math.max(0, Math.min(i, pw9Var.length())));
                return;
        }
    }
}
