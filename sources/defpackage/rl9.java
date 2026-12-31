package defpackage;
public final class rl9 implements Runnable {
    public final byte a;
    public final gk9 b;
    public final int c;

    public rl9(gk9 gk9Var, int i, byte b) {
        this.a = b;
        this.b = gk9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gk9 gk9Var = this.b;
        switch (b) {
            case 0:
                gk9Var.P();
                gk9Var.setSelection(Math.max(0, Math.min(i, gk9Var.length())));
                return;
            case 1:
                gk9Var.P();
                gk9Var.setSelection(Math.max(0, Math.min(i, gk9Var.length())));
                return;
            case 2:
                gk9Var.P();
                gk9Var.setSelection(Math.max(0, Math.min(i, gk9Var.length())));
                return;
            case 3:
                gk9Var.P();
                gk9Var.setSelection(Math.min(i, gk9Var.length()));
                return;
            default:
                gk9Var.P();
                gk9Var.setSelection(Math.max(0, Math.min(i, gk9Var.length())));
                return;
        }
    }
}
