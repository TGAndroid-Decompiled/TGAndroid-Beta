package defpackage;
public final class ar9 {
    public final byte a;
    public final g88 b;

    public ar9(g88 g88Var, byte b) {
        this.a = b;
        this.b = g88Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        g88 g88Var = this.b;
        switch (b) {
            case 0:
                ((kt9) g88Var.b).i.post(new at9(g88Var, exc, (byte) 0));
                return;
            default:
                ((kt9) g88Var.b).i.post(new at9(g88Var, exc, (byte) 1));
                return;
        }
    }
}
