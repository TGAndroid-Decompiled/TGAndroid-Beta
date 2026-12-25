package defpackage;
public final class bc8 implements Runnable {
    public final byte a;
    public final xc8 b;
    public final r6a c;

    public bc8(xc8 xc8Var, r6a r6aVar, byte b) {
        this.a = b;
        this.b = xc8Var;
        this.c = r6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r6a r6aVar = this.c;
        xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                xc8Var.x0(r6aVar, true);
                return;
            default:
                xc8Var.v0(r6aVar);
                return;
        }
    }
}
