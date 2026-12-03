package defpackage;
public final class qs9 {
    public final byte a;
    public final xc9 b;

    public qs9(xc9 xc9Var, byte b) {
        this.a = b;
        this.b = xc9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        xc9 xc9Var = this.b;
        switch (b) {
            case 0:
                ((su9) xc9Var.b).i.post(new iu9(xc9Var, exc, (byte) 0));
                return;
            default:
                ((su9) xc9Var.b).i.post(new iu9(xc9Var, exc, (byte) 1));
                return;
        }
    }
}
