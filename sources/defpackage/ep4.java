package defpackage;
public final class ep4 implements Runnable {
    public final byte a;
    public final jp4 b;
    public final fq9 c;

    public ep4(jp4 jp4Var, fq9 fq9Var, byte b) {
        this.a = b;
        this.b = jp4Var;
        this.c = fq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fq9 fq9Var = this.c;
        jp4 jp4Var = this.b;
        jp4Var.getClass();
        switch (b) {
            case 0:
                nm.i3(new ep4(jp4Var, fq9Var, (byte) 1), 320L);
                return;
            default:
                fq9Var.a(new fn3(jp4Var, (byte) 9));
                return;
        }
    }
}
