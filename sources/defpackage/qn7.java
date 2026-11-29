package defpackage;
public final class qn7 implements Runnable {
    public final byte a;
    public final xn7 b;

    public qn7(xn7 xn7Var, byte b) {
        this.a = b;
        this.b = xn7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xn7 xn7Var = this.b;
        switch (b) {
            case 0:
                hm.t1(xn7Var.l1);
                return;
            default:
                hm.E3(xn7Var.m1.getEditText());
                return;
        }
    }
}
