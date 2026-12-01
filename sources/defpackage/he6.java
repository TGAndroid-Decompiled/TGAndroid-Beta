package defpackage;
public final class he6 implements Runnable {
    public final byte a;
    public final uv5 b;
    public final qe6 c;

    public he6(uv5 uv5Var, qe6 qe6Var, byte b) {
        this.a = b;
        this.b = uv5Var;
        this.c = qe6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qe6 qe6Var = this.c;
        uv5 uv5Var = this.b;
        switch (b) {
            case 0:
                uv5Var.run();
                qe6Var.a();
                return;
            default:
                uv5Var.run();
                qe6Var.a();
                return;
        }
    }
}
