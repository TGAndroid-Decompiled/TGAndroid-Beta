package defpackage;
public final class fm9 implements Runnable {
    public final byte a;
    public final tk9 b;
    public final int c;

    public fm9(tk9 tk9Var, int i, byte b) {
        this.a = b;
        this.b = tk9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tk9 tk9Var = this.b;
        switch (b) {
            case 0:
                tk9Var.O();
                tk9Var.setSelection(Math.max(0, Math.min(i, tk9Var.length())));
                return;
            case 1:
                tk9Var.O();
                tk9Var.setSelection(Math.max(0, Math.min(i, tk9Var.length())));
                return;
            case 2:
                tk9Var.O();
                tk9Var.setSelection(Math.max(0, Math.min(i, tk9Var.length())));
                return;
            case 3:
                tk9Var.O();
                tk9Var.setSelection(Math.min(i, tk9Var.length()));
                return;
            default:
                tk9Var.O();
                tk9Var.setSelection(Math.max(0, Math.min(i, tk9Var.length())));
                return;
        }
    }
}
