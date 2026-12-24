package defpackage;
public final class p68 implements Runnable {
    public final byte a;
    public final l78 b;
    public final k0a c;

    public p68(l78 l78Var, k0a k0aVar, byte b) {
        this.a = b;
        this.b = l78Var;
        this.c = k0aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k0a k0aVar = this.c;
        l78 l78Var = this.b;
        switch (b) {
            case 0:
                l78Var.x0(k0aVar, true);
                return;
            default:
                l78Var.v0(k0aVar);
                return;
        }
    }
}
