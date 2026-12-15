package defpackage;
public final class nb9 implements Runnable {
    public final byte a;
    public final sp0 b;
    public final db9 c;

    public nb9(sp0 sp0Var, db9 db9Var, byte b) {
        this.a = b;
        this.b = sp0Var;
        this.c = db9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        db9 db9Var = this.c;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new nb9(sp0Var, db9Var, (byte) 1));
                return;
            default:
                sp0Var.removeView(db9Var);
                return;
        }
    }
}
