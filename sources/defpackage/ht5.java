package defpackage;
public final class ht5 implements Runnable {
    public final byte a;
    public final jt5 b;
    public final e78 c;

    public ht5(jt5 jt5Var, e78 e78Var, byte b) {
        this.a = b;
        this.b = jt5Var;
        this.c = e78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e78 e78Var = this.c;
        jt5 jt5Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new ht5(jt5Var, e78Var, (byte) 1));
                return;
            default:
                jt5Var.i = e78Var.a;
                return;
        }
    }
}
