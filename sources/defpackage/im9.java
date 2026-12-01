package defpackage;
public final class im9 implements Runnable {
    public final byte a;
    public final wk9 b;
    public final int c;

    public im9(wk9 wk9Var, int i, byte b) {
        this.a = b;
        this.b = wk9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wk9 wk9Var = this.b;
        switch (b) {
            case 0:
                wk9Var.O();
                wk9Var.setSelection(Math.max(0, Math.min(i, wk9Var.length())));
                return;
            case 1:
                wk9Var.O();
                wk9Var.setSelection(Math.max(0, Math.min(i, wk9Var.length())));
                return;
            case 2:
                wk9Var.O();
                wk9Var.setSelection(Math.max(0, Math.min(i, wk9Var.length())));
                return;
            case 3:
                wk9Var.O();
                wk9Var.setSelection(Math.min(i, wk9Var.length()));
                return;
            default:
                wk9Var.O();
                wk9Var.setSelection(Math.max(0, Math.min(i, wk9Var.length())));
                return;
        }
    }
}
