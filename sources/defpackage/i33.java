package defpackage;
public final class i33 implements Runnable {
    public final byte a;
    public final p23 b;
    public final by4 c;

    public i33(p23 p23Var, by4 by4Var, byte b) {
        this.a = b;
        this.b = p23Var;
        this.c = by4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        p23 p23Var = this.b;
        switch (b) {
            case 0:
                p23Var.f(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new ay4("No provider data returned", (byte) 2);
                }
                p23Var.f(obj);
                return;
            default:
                p23Var.f(obj);
                return;
        }
    }
}
