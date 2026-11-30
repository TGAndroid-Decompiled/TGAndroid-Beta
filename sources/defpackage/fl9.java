package defpackage;
public final class fl9 implements Runnable {
    public final byte a;
    public final tj9 b;
    public final int c;

    public fl9(tj9 tj9Var, int i, byte b) {
        this.a = b;
        this.b = tj9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tj9 tj9Var = this.b;
        switch (b) {
            case 0:
                tj9Var.O();
                tj9Var.setSelection(Math.max(0, Math.min(i, tj9Var.length())));
                return;
            case 1:
                tj9Var.O();
                tj9Var.setSelection(Math.max(0, Math.min(i, tj9Var.length())));
                return;
            case 2:
                tj9Var.O();
                tj9Var.setSelection(Math.max(0, Math.min(i, tj9Var.length())));
                return;
            case 3:
                tj9Var.O();
                tj9Var.setSelection(Math.min(i, tj9Var.length()));
                return;
            default:
                tj9Var.O();
                tj9Var.setSelection(Math.max(0, Math.min(i, tj9Var.length())));
                return;
        }
    }
}
