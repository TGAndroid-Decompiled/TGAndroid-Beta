package defpackage;
public final class fd6 implements Runnable {
    public final byte a;
    public final jd6 b;

    public fd6(jd6 jd6Var, byte b) {
        this.a = b;
        this.b = jd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jd6 jd6Var = this.b;
        switch (b) {
            case 0:
                jd6Var.b();
                return;
            case 1:
                jd6Var.v(new s4d(), false);
                return;
            default:
                jd6Var.c();
                return;
        }
    }
}
