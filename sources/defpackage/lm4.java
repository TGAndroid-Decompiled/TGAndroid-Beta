package defpackage;
public final class lm4 implements Runnable {
    public final byte a;
    public final qm4 b;
    public final km9 c;

    public lm4(qm4 qm4Var, km9 km9Var, byte b) {
        this.a = b;
        this.b = qm4Var;
        this.c = km9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        km9 km9Var = this.c;
        qm4 qm4Var = this.b;
        qm4Var.getClass();
        switch (b) {
            case 0:
                gl.e3(new lm4(qm4Var, km9Var, (byte) 1), 320L);
                return;
            default:
                km9Var.a(new dl3(qm4Var, (byte) 9));
                return;
        }
    }
}
