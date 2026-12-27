package defpackage;
public final class n4a {
    public final byte a;
    public final qs8 b;

    public n4a(qs8 qs8Var, byte b) {
        this.a = b;
        this.b = qs8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        qs8 qs8Var = this.b;
        switch (b) {
            case 0:
                ((y6a) qs8Var.b).i.post(new n6a(qs8Var, exc, (byte) 0));
                return;
            default:
                ((y6a) qs8Var.b).i.post(new n6a(qs8Var, exc, (byte) 1));
                return;
        }
    }
}
