package defpackage;
public final class mr7 implements Runnable {
    public final byte a;
    public final sr7 b;

    public mr7(sr7 sr7Var, byte b) {
        this.a = b;
        this.b = sr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sr7 sr7Var = this.b;
        switch (b) {
            case 0:
                bm.w1(sr7Var.h1);
                return;
            default:
                bm.H3(sr7Var.i1.getEditText());
                return;
        }
    }
}
