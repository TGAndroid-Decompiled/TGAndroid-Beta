package defpackage;
public final class mp7 implements Runnable {
    public final byte a;
    public final tp7 b;

    public mp7(tp7 tp7Var, byte b) {
        this.a = b;
        this.b = tp7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tp7 tp7Var = this.b;
        switch (b) {
            case 0:
                ol.u1(tp7Var.h1);
                return;
            default:
                ol.F3(tp7Var.i1.getEditText());
                return;
        }
    }
}
