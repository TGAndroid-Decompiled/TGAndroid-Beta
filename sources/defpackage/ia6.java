package defpackage;
public final class ia6 implements Runnable {
    public final byte a;
    public final na6 b;

    public ia6(na6 na6Var, byte b) {
        this.a = b;
        this.b = na6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        na6 na6Var = this.b;
        switch (b) {
            case 0:
                na6Var.b();
                return;
            default:
                na6Var.c();
                return;
        }
    }
}
