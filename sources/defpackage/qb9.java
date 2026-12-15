package defpackage;
public final class qb9 implements Runnable {
    public final byte a;
    public final sp0 b;
    public final gb9 c;

    public qb9(sp0 sp0Var, gb9 gb9Var, byte b) {
        this.a = b;
        this.b = sp0Var;
        this.c = gb9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gb9 gb9Var = this.c;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new qb9(sp0Var, gb9Var, (byte) 1));
                return;
            default:
                sp0Var.removeView(gb9Var);
                return;
        }
    }
}
