package defpackage;
public final class ir9 implements Runnable {
    public final byte a;
    public final wp9 b;
    public final int c;

    public ir9(wp9 wp9Var, int i, byte b) {
        this.a = b;
        this.b = wp9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                wp9Var.P();
                wp9Var.setSelection(Math.max(0, Math.min(i, wp9Var.length())));
                return;
            case 1:
                wp9Var.P();
                wp9Var.setSelection(Math.max(0, Math.min(i, wp9Var.length())));
                return;
            case 2:
                wp9Var.P();
                wp9Var.setSelection(Math.max(0, Math.min(i, wp9Var.length())));
                return;
            case 3:
                wp9Var.P();
                wp9Var.setSelection(Math.min(i, wp9Var.length()));
                return;
            default:
                wp9Var.P();
                wp9Var.setSelection(Math.max(0, Math.min(i, wp9Var.length())));
                return;
        }
    }
}
