package defpackage;
public final class iq9 implements Runnable {
    public final byte a;
    public final vo9 b;
    public final int c;

    public iq9(vo9 vo9Var, int i, byte b) {
        this.a = b;
        this.b = vo9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vo9 vo9Var = this.b;
        switch (b) {
            case 0:
                vo9Var.P();
                vo9Var.setSelection(Math.max(0, Math.min(i, vo9Var.length())));
                return;
            case 1:
                vo9Var.P();
                vo9Var.setSelection(Math.max(0, Math.min(i, vo9Var.length())));
                return;
            case 2:
                vo9Var.P();
                vo9Var.setSelection(Math.max(0, Math.min(i, vo9Var.length())));
                return;
            case 3:
                vo9Var.P();
                vo9Var.setSelection(Math.min(i, vo9Var.length()));
                return;
            default:
                vo9Var.P();
                vo9Var.setSelection(Math.max(0, Math.min(i, vo9Var.length())));
                return;
        }
    }
}
