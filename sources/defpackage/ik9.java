package defpackage;
public final class ik9 implements Runnable {
    public final byte a;
    public final vi9 b;
    public final int c;

    public ik9(vi9 vi9Var, int i, byte b) {
        this.a = b;
        this.b = vi9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vi9 vi9Var = this.b;
        switch (b) {
            case 0:
                vi9Var.O();
                vi9Var.setSelection(Math.max(0, Math.min(i, vi9Var.length())));
                return;
            case 1:
                vi9Var.O();
                vi9Var.setSelection(Math.max(0, Math.min(i, vi9Var.length())));
                return;
            case 2:
                vi9Var.O();
                vi9Var.setSelection(Math.max(0, Math.min(i, vi9Var.length())));
                return;
            case 3:
                vi9Var.O();
                vi9Var.setSelection(Math.min(i, vi9Var.length()));
                return;
            default:
                vi9Var.O();
                vi9Var.setSelection(Math.max(0, Math.min(i, vi9Var.length())));
                return;
        }
    }
}
