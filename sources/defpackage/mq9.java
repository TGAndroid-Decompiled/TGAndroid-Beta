package defpackage;
public final class mq9 implements Runnable {
    public final byte a;
    public final yo9 b;
    public final int c;

    public mq9(yo9 yo9Var, int i, byte b) {
        this.a = b;
        this.b = yo9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yo9 yo9Var = this.b;
        switch (b) {
            case 0:
                yo9Var.P();
                yo9Var.setSelection(Math.max(0, Math.min(i, yo9Var.length())));
                return;
            case 1:
                yo9Var.P();
                yo9Var.setSelection(Math.max(0, Math.min(i, yo9Var.length())));
                return;
            case 2:
                yo9Var.P();
                yo9Var.setSelection(Math.max(0, Math.min(i, yo9Var.length())));
                return;
            case 3:
                yo9Var.P();
                yo9Var.setSelection(Math.min(i, yo9Var.length()));
                return;
            default:
                yo9Var.P();
                yo9Var.setSelection(Math.max(0, Math.min(i, yo9Var.length())));
                return;
        }
    }
}
