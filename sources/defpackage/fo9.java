package defpackage;
public final class fo9 implements Runnable {
    public final byte a;
    public final tm9 b;
    public final int c;

    public fo9(tm9 tm9Var, int i, byte b) {
        this.a = b;
        this.b = tm9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tm9 tm9Var = this.b;
        switch (b) {
            case 0:
                tm9Var.P();
                tm9Var.setSelection(Math.max(0, Math.min(i, tm9Var.length())));
                return;
            case 1:
                tm9Var.P();
                tm9Var.setSelection(Math.max(0, Math.min(i, tm9Var.length())));
                return;
            case 2:
                tm9Var.P();
                tm9Var.setSelection(Math.max(0, Math.min(i, tm9Var.length())));
                return;
            case 3:
                tm9Var.P();
                tm9Var.setSelection(Math.min(i, tm9Var.length()));
                return;
            default:
                tm9Var.P();
                tm9Var.setSelection(Math.max(0, Math.min(i, tm9Var.length())));
                return;
        }
    }
}
