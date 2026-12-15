package defpackage;
public final class p13 implements Runnable {
    public final byte a;
    public final ne1 b;
    public final ud1 c;

    public p13(ne1 ne1Var, ud1 ud1Var, byte b) {
        this.a = b;
        this.b = ne1Var;
        this.c = ud1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ud1 ud1Var = this.c;
        ne1 ne1Var = this.b;
        switch (b) {
            case 0:
                ne1Var.a(ud1Var);
                return;
            default:
                ne1Var.a(ud1Var);
                return;
        }
    }
}
