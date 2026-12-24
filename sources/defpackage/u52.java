package defpackage;
public final class u52 implements Runnable {
    public final byte a;
    public final c62 b;
    public final uq5 c;

    public u52(c62 c62Var, uq5 uq5Var, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = uq5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uq5 uq5Var = this.c;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((ko2) uq5Var).w();
                } catch (Exception unused) {
                }
                bm.g3(new u52(c62Var, uq5Var, (byte) 1));
                return;
            default:
                c62Var.i0(uq5Var);
                return;
        }
    }
}
