package defpackage;
public final class dn1 implements Runnable {
    public final byte a;
    public final hn1 b;

    public dn1(hn1 hn1Var, byte b) {
        this.a = b;
        this.b = hn1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hn1 hn1Var = this.b;
        switch (b) {
            case 0:
                en1 en1Var = hn1Var.o0;
                if (en1Var != null) {
                    en1Var.N0(hn1Var);
                    return;
                }
                return;
            default:
                hn1Var.requestLayout();
                return;
        }
    }
}
