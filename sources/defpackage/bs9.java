package defpackage;
public final class bs9 {
    public final byte a;
    public final xm8 b;

    public bs9(xm8 xm8Var, byte b) {
        this.a = b;
        this.b = xm8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        xm8 xm8Var = this.b;
        switch (b) {
            case 0:
                ((du9) xm8Var.b).i.post(new tt9(xm8Var, exc, (byte) 0));
                return;
            default:
                ((du9) xm8Var.b).i.post(new tt9(xm8Var, exc, (byte) 1));
                return;
        }
    }
}
