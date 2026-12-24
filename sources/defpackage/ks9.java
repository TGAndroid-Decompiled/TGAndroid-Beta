package defpackage;
public final class ks9 implements Runnable {
    public final byte a;
    public final wq9 b;
    public final int c;

    public ks9(wq9 wq9Var, int i, byte b) {
        this.a = b;
        this.b = wq9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wq9 wq9Var = this.b;
        switch (b) {
            case 0:
                wq9Var.P();
                wq9Var.setSelection(Math.max(0, Math.min(i, wq9Var.length())));
                return;
            case 1:
                wq9Var.P();
                wq9Var.setSelection(Math.max(0, Math.min(i, wq9Var.length())));
                return;
            case 2:
                wq9Var.P();
                wq9Var.setSelection(Math.max(0, Math.min(i, wq9Var.length())));
                return;
            case 3:
                wq9Var.P();
                wq9Var.setSelection(Math.min(i, wq9Var.length()));
                return;
            default:
                wq9Var.P();
                wq9Var.setSelection(Math.max(0, Math.min(i, wq9Var.length())));
                return;
        }
    }
}
