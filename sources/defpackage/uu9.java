package defpackage;
public final class uu9 {
    public final byte a;
    public final uj9 b;

    public uu9(uj9 uj9Var, byte b) {
        this.a = b;
        this.b = uj9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        uj9 uj9Var = this.b;
        switch (b) {
            case 0:
                ((ww9) uj9Var.b).i.post(new lw9(uj9Var, exc, (byte) 0));
                return;
            default:
                ((ww9) uj9Var.b).i.post(new lw9(uj9Var, exc, (byte) 1));
                return;
        }
    }
}
