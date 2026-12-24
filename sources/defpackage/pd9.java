package defpackage;
public final class pd9 implements Runnable {
    public final byte a;
    public final qp0 b;
    public final fd9 c;

    public pd9(qp0 qp0Var, fd9 fd9Var, byte b) {
        this.a = b;
        this.b = qp0Var;
        this.c = fd9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fd9 fd9Var = this.c;
        qp0 qp0Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new pd9(qp0Var, fd9Var, (byte) 1));
                return;
            default:
                qp0Var.removeView(fd9Var);
                return;
        }
    }
}
