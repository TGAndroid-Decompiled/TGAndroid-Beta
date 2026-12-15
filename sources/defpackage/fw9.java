package defpackage;
public final class fw9 {
    public final byte a;
    public final s89 b;

    public fw9(s89 s89Var, byte b) {
        this.a = b;
        this.b = s89Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        s89 s89Var = this.b;
        switch (b) {
            case 0:
                ((gy9) s89Var.b).i.post(new wx9(s89Var, exc, (byte) 0));
                return;
            default:
                ((gy9) s89Var.b).i.post(new wx9(s89Var, exc, (byte) 1));
                return;
        }
    }
}
