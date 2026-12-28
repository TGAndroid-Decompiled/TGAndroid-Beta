package defpackage;
public final class db9 implements Runnable {
    public final byte a;
    public final fq0 b;
    public final sa9 c;

    public db9(fq0 fq0Var, sa9 sa9Var, byte b) {
        this.a = b;
        this.b = fq0Var;
        this.c = sa9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sa9 sa9Var = this.c;
        fq0 fq0Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new db9(fq0Var, sa9Var, (byte) 1));
                return;
            default:
                fq0Var.removeView(sa9Var);
                return;
        }
    }
}
