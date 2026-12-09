package defpackage;
public final class lp9 implements Runnable {
    public final byte a;
    public final yn9 b;
    public final int c;

    public lp9(yn9 yn9Var, int i, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.P();
                yn9Var.setSelection(Math.max(0, Math.min(i, yn9Var.length())));
                return;
            case 1:
                yn9Var.P();
                yn9Var.setSelection(Math.max(0, Math.min(i, yn9Var.length())));
                return;
            case 2:
                yn9Var.P();
                yn9Var.setSelection(Math.max(0, Math.min(i, yn9Var.length())));
                return;
            case 3:
                yn9Var.P();
                yn9Var.setSelection(Math.min(i, yn9Var.length()));
                return;
            default:
                yn9Var.P();
                yn9Var.setSelection(Math.max(0, Math.min(i, yn9Var.length())));
                return;
        }
    }
}
