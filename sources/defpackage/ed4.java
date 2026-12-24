package defpackage;
public final class ed4 implements Runnable {
    public final byte a;
    public final jd4 b;

    public ed4(jd4 jd4Var, byte b) {
        this.a = b;
        this.b = jd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jd4 jd4Var = this.b;
        switch (b) {
            case 0:
                jd4Var.U = false;
                jd4Var.T = true;
                jd4Var.g();
                return;
            default:
                jd4Var.post(new ed4(jd4Var, (byte) 0));
                return;
        }
    }
}
