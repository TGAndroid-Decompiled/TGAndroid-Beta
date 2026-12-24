package defpackage;
public final class em1 implements Runnable {
    public final byte a;
    public final im1 b;

    public em1(im1 im1Var, byte b) {
        this.a = b;
        this.b = im1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        im1 im1Var = this.b;
        switch (b) {
            case 0:
                fm1 fm1Var = im1Var.l0;
                if (fm1Var != null) {
                    fm1Var.J(im1Var);
                    return;
                }
                return;
            default:
                im1Var.requestLayout();
                return;
        }
    }
}
