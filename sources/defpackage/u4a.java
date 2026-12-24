package defpackage;
public final class u4a {
    public final byte a;
    public final zp8 b;

    public u4a(zp8 zp8Var, byte b) {
        this.a = b;
        this.b = zp8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        zp8 zp8Var = this.b;
        switch (b) {
            case 0:
                ((f7a) zp8Var.b).i.post(new u6a(zp8Var, exc, (byte) 0));
                return;
            default:
                ((f7a) zp8Var.b).i.post(new u6a(zp8Var, exc, (byte) 1));
                return;
        }
    }
}
