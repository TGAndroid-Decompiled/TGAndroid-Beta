package defpackage;
public final class bs7 implements Runnable {
    public final byte a;
    public final hs7 b;

    public bs7(hs7 hs7Var, byte b) {
        this.a = b;
        this.b = hs7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hs7 hs7Var = this.b;
        switch (b) {
            case 0:
                bm.w1(hs7Var.h1);
                return;
            default:
                bm.H3(hs7Var.i1.getEditText());
                return;
        }
    }
}
