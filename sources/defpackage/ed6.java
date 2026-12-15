package defpackage;
public final class ed6 implements Runnable {
    public final byte a;
    public final fd6 b;
    public final jd6 c;

    public ed6(fd6 fd6Var, jd6 jd6Var, byte b) {
        this.a = b;
        this.b = fd6Var;
        this.c = jd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jd6 jd6Var = this.c;
        fd6 fd6Var = this.b;
        switch (b) {
            case 0:
                fd6Var.l(jd6Var, false);
                return;
            default:
                fd6Var.l(jd6Var, false);
                return;
        }
    }
}
