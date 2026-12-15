package defpackage;
public final class nq9 implements Runnable {
    public final byte a;
    public final zo9 b;
    public final int c;

    public nq9(zo9 zo9Var, int i, byte b) {
        this.a = b;
        this.b = zo9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zo9 zo9Var = this.b;
        switch (b) {
            case 0:
                zo9Var.P();
                zo9Var.setSelection(Math.max(0, Math.min(i, zo9Var.length())));
                return;
            case 1:
                zo9Var.P();
                zo9Var.setSelection(Math.max(0, Math.min(i, zo9Var.length())));
                return;
            case 2:
                zo9Var.P();
                zo9Var.setSelection(Math.max(0, Math.min(i, zo9Var.length())));
                return;
            case 3:
                zo9Var.P();
                zo9Var.setSelection(Math.min(i, zo9Var.length()));
                return;
            default:
                zo9Var.P();
                zo9Var.setSelection(Math.max(0, Math.min(i, zo9Var.length())));
                return;
        }
    }
}
