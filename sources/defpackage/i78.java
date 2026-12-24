package defpackage;
public final class i78 implements Runnable {
    public final byte a;
    public final k78 b;

    public i78(k78 k78Var, byte b) {
        this.a = b;
        this.b = k78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k78 k78Var = this.b;
        switch (b) {
            case 0:
                k78Var.j0();
                return;
            default:
                k78Var.i0();
                return;
        }
    }
}
