package defpackage;
public final class dz9 implements Runnable {
    public final byte a;
    public final px9 b;
    public final int c;

    public dz9(px9 px9Var, int i, byte b) {
        this.a = b;
        this.b = px9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        px9 px9Var = this.b;
        switch (b) {
            case 0:
                px9Var.P();
                px9Var.setSelection(Math.max(0, Math.min(i, px9Var.length())));
                return;
            case 1:
                px9Var.P();
                px9Var.setSelection(Math.max(0, Math.min(i, px9Var.length())));
                return;
            case 2:
                px9Var.P();
                px9Var.setSelection(Math.max(0, Math.min(i, px9Var.length())));
                return;
            case 3:
                px9Var.P();
                px9Var.setSelection(Math.min(i, px9Var.length()));
                return;
            default:
                px9Var.P();
                px9Var.setSelection(Math.max(0, Math.min(i, px9Var.length())));
                return;
        }
    }
}
