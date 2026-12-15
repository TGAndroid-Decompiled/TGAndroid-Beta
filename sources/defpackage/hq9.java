package defpackage;
public final class hq9 implements Runnable {
    public final byte a;
    public final kr9 b;
    public final og9 c;

    public hq9(kr9 kr9Var, og9 og9Var, byte b) {
        this.a = b;
        this.b = kr9Var;
        this.c = og9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        og9 og9Var = this.c;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                kr9Var.setItemAnimator(og9Var);
                return;
            case 1:
                kr9Var.setItemAnimator(og9Var);
                return;
            default:
                kr9Var.setItemAnimator(og9Var);
                return;
        }
    }
}
