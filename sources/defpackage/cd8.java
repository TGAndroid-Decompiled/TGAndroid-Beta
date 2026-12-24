package defpackage;
public final class cd8 implements Runnable {
    public final byte a;
    public final xd8 b;
    public final r7a c;

    public cd8(xd8 xd8Var, r7a r7aVar, byte b) {
        this.a = b;
        this.b = xd8Var;
        this.c = r7aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r7a r7aVar = this.c;
        xd8 xd8Var = this.b;
        switch (b) {
            case 0:
                xd8Var.x0(r7aVar, true);
                return;
            default:
                xd8Var.v0(r7aVar);
                return;
        }
    }
}
