package defpackage;
public final class t52 implements Runnable {
    public final byte a;
    public final b62 b;
    public final mq5 c;

    public t52(b62 b62Var, mq5 mq5Var, byte b) {
        this.a = b;
        this.b = b62Var;
        this.c = mq5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mq5 mq5Var = this.c;
        b62 b62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((vn2) mq5Var).z();
                } catch (Exception unused) {
                }
                nm.h3(new t52(b62Var, mq5Var, (byte) 1));
                return;
            default:
                b62Var.j0(mq5Var);
                return;
        }
    }
}
