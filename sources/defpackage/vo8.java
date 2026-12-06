package defpackage;
public final class vo8 implements Runnable {
    public final byte a;
    public final fp8 b;

    public vo8(fp8 fp8Var, boolean z) {
        this.a = (byte) 0;
        this.b = fp8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fp8 fp8Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new vo8(fp8Var, (byte) 3));
                qd2 qd2Var = fp8Var.M;
                if (qd2Var != null) {
                    qd2Var.setVisibility(0);
                    qd2 qd2Var2 = fp8Var.M;
                    qd2Var2.f6 = null;
                    qd2Var2.invalidate();
                }
                zu1 zu1Var = fp8Var.f0;
                if (zu1Var != null) {
                    ul.e3(zu1Var);
                    fp8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                fp8Var.b(false);
                return;
            case 2:
                fp8Var.b(false);
                return;
            default:
                fp8Var.c();
                return;
        }
    }

    public vo8(fp8 fp8Var, byte b) {
        this.a = b;
        this.b = fp8Var;
    }
}
