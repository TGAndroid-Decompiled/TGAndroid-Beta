package defpackage;
public final class kab implements Runnable {
    public final byte a;
    public final cx5 b;

    public kab(cx5 cx5Var, byte b) {
        this.a = b;
        this.b = cx5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cx5 cx5Var = this.b;
        switch (b) {
            case 0:
                cx5Var.b();
                return;
            default:
                cx5Var.b();
                return;
        }
    }
}
