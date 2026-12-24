package defpackage;
public final class dt7 implements Runnable {
    public final byte a;
    public final jt7 b;

    public dt7(jt7 jt7Var, byte b) {
        this.a = b;
        this.b = jt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jt7 jt7Var = this.b;
        switch (b) {
            case 0:
                bm.x1(jt7Var.h1);
                return;
            default:
                bm.I3(jt7Var.i1.getEditText());
                return;
        }
    }
}
