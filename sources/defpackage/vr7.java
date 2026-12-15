package defpackage;
public final class vr7 implements Runnable {
    public final byte a;
    public final bs7 b;

    public vr7(bs7 bs7Var, byte b) {
        this.a = b;
        this.b = bs7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bs7 bs7Var = this.b;
        switch (b) {
            case 0:
                bm.w1(bs7Var.h1);
                return;
            default:
                bm.H3(bs7Var.i1.getEditText());
                return;
        }
    }
}
