package defpackage;
public final class c53 implements Runnable {
    public final byte a;
    public final j43 b;
    public final wy4 c;

    public c53(j43 j43Var, wy4 wy4Var, byte b) {
        this.a = b;
        this.b = j43Var;
        this.c = wy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        j43 j43Var = this.b;
        switch (b) {
            case 0:
                j43Var.F(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new vy4("No provider data returned", (byte) 2);
                }
                j43Var.F(obj);
                return;
            default:
                j43Var.F(obj);
                return;
        }
    }
}
