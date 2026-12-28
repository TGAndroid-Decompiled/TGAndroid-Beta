package defpackage;
public final class j9a implements Runnable {
    public final byte a;
    public final p00 b;

    public j9a(p00 p00Var, byte b) {
        this.a = b;
        this.b = p00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p00 p00Var = this.b;
        switch (b) {
            case 0:
                nm.J3(((n8a) p00Var.j2).h);
                return;
            default:
                p00Var.requestFocus();
                return;
        }
    }
}
