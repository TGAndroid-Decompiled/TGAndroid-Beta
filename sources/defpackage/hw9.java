package defpackage;
public final class hw9 {
    public final byte a;
    public final u89 b;

    public hw9(u89 u89Var, byte b) {
        this.a = b;
        this.b = u89Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        u89 u89Var = this.b;
        switch (b) {
            case 0:
                ((iy9) u89Var.b).i.post(new yx9(u89Var, exc, (byte) 0));
                return;
            default:
                ((iy9) u89Var.b).i.post(new yx9(u89Var, exc, (byte) 1));
                return;
        }
    }
}
