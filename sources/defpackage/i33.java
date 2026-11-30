package defpackage;
public final class i33 implements Runnable {
    public final byte a;
    public final q23 b;
    public final vv4 c;

    public i33(q23 q23Var, vv4 vv4Var, byte b) {
        this.a = b;
        this.b = q23Var;
        this.c = vv4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        q23 q23Var = this.b;
        switch (b) {
            case 0:
                q23Var.B(obj);
                return;
            case 1:
                if (obj == null) {
                    obj = new uv4("No provider data returned", (byte) 2);
                }
                q23Var.B(obj);
                return;
            default:
                q23Var.B(obj);
                return;
        }
    }
}
