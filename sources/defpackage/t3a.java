package defpackage;
public final class t3a {
    public final byte a;
    public final ap8 b;

    public t3a(ap8 ap8Var, byte b) {
        this.a = b;
        this.b = ap8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        ap8 ap8Var = this.b;
        switch (b) {
            case 0:
                ((f6a) ap8Var.b).i.post(new u5a(ap8Var, exc, (byte) 0));
                return;
            default:
                ((f6a) ap8Var.b).i.post(new u5a(ap8Var, exc, (byte) 1));
                return;
        }
    }
}
