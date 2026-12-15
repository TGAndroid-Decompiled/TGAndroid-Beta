package defpackage;
public final class pq9 implements Runnable {
    public final byte a;
    public final bp9 b;
    public final int c;

    public pq9(bp9 bp9Var, int i, byte b) {
        this.a = b;
        this.b = bp9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        bp9 bp9Var = this.b;
        switch (b) {
            case 0:
                bp9Var.P();
                bp9Var.setSelection(Math.max(0, Math.min(i, bp9Var.length())));
                return;
            case 1:
                bp9Var.P();
                bp9Var.setSelection(Math.max(0, Math.min(i, bp9Var.length())));
                return;
            case 2:
                bp9Var.P();
                bp9Var.setSelection(Math.max(0, Math.min(i, bp9Var.length())));
                return;
            case 3:
                bp9Var.P();
                bp9Var.setSelection(Math.min(i, bp9Var.length()));
                return;
            default:
                bp9Var.P();
                bp9Var.setSelection(Math.max(0, Math.min(i, bp9Var.length())));
                return;
        }
    }
}
