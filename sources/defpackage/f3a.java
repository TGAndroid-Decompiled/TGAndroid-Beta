package defpackage;
public final class f3a {
    public final byte a;
    public final pf9 b;

    public f3a(pf9 pf9Var, byte b) {
        this.a = b;
        this.b = pf9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        pf9 pf9Var = this.b;
        switch (b) {
            case 0:
                ((r5a) pf9Var.b).i.post(new g5a(pf9Var, exc, (byte) 0));
                return;
            default:
                ((r5a) pf9Var.b).i.post(new g5a(pf9Var, exc, (byte) 1));
                return;
        }
    }
}
