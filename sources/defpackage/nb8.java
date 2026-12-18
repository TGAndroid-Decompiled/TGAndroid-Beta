package defpackage;
public final class nb8 implements Runnable {
    public final byte a;
    public final ic8 b;
    public final d6a c;

    public nb8(ic8 ic8Var, d6a d6aVar, byte b) {
        this.a = b;
        this.b = ic8Var;
        this.c = d6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d6a d6aVar = this.c;
        ic8 ic8Var = this.b;
        switch (b) {
            case 0:
                ic8Var.x0(d6aVar, true);
                return;
            default:
                ic8Var.v0(d6aVar);
                return;
        }
    }
}
