package defpackage;
public final class k09 implements Runnable {
    public final byte a;
    public final n09 b;

    public k09(n09 n09Var, byte b) {
        this.a = b;
        this.b = n09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n09 n09Var = this.b;
        switch (b) {
            case 0:
                n09Var.a(true);
                return;
            default:
                n09Var.d();
                return;
        }
    }
}
