package defpackage;
public final class f13 implements Runnable {
    public final byte a;
    public final ke1 b;
    public final rd1 c;

    public f13(ke1 ke1Var, rd1 rd1Var, byte b) {
        this.a = b;
        this.b = ke1Var;
        this.c = rd1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rd1 rd1Var = this.c;
        ke1 ke1Var = this.b;
        switch (b) {
            case 0:
                ke1Var.a(rd1Var);
                return;
            default:
                ke1Var.a(rd1Var);
                return;
        }
    }
}
