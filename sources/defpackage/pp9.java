package defpackage;
public final class pp9 implements Runnable {
    public final byte a;
    public final do9 b;
    public final int c;

    public pp9(do9 do9Var, int i, byte b) {
        this.a = b;
        this.b = do9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        do9 do9Var = this.b;
        switch (b) {
            case 0:
                do9Var.P();
                do9Var.setSelection(Math.max(0, Math.min(i, do9Var.length())));
                return;
            case 1:
                do9Var.P();
                do9Var.setSelection(Math.max(0, Math.min(i, do9Var.length())));
                return;
            case 2:
                do9Var.P();
                do9Var.setSelection(Math.max(0, Math.min(i, do9Var.length())));
                return;
            case 3:
                do9Var.P();
                do9Var.setSelection(Math.min(i, do9Var.length()));
                return;
            default:
                do9Var.P();
                do9Var.setSelection(Math.max(0, Math.min(i, do9Var.length())));
                return;
        }
    }
}
