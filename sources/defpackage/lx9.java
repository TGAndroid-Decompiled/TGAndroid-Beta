package defpackage;
public final class lx9 implements Runnable {
    public final byte a;
    public final yv9 b;
    public final int c;

    public lx9(yv9 yv9Var, int i, byte b) {
        this.a = b;
        this.b = yv9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                yv9Var.P();
                yv9Var.setSelection(Math.max(0, Math.min(i, yv9Var.length())));
                return;
            case 1:
                yv9Var.P();
                yv9Var.setSelection(Math.max(0, Math.min(i, yv9Var.length())));
                return;
            case 2:
                yv9Var.P();
                yv9Var.setSelection(Math.max(0, Math.min(i, yv9Var.length())));
                return;
            case 3:
                yv9Var.P();
                yv9Var.setSelection(Math.min(i, yv9Var.length()));
                return;
            default:
                yv9Var.P();
                yv9Var.setSelection(Math.max(0, Math.min(i, yv9Var.length())));
                return;
        }
    }
}
