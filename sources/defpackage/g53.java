package defpackage;
public final class g53 implements Runnable {
    public final byte a;
    public final n43 b;
    public final yy4 c;

    public g53(n43 n43Var, yy4 yy4Var, byte b) {
        this.a = b;
        this.b = n43Var;
        this.c = yy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        n43 n43Var = this.b;
        switch (b) {
            case 0:
                n43Var.D(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new xy4("No provider data returned", (byte) 2);
                }
                n43Var.D(obj);
                return;
            default:
                n43Var.D(obj);
                return;
        }
    }
}
