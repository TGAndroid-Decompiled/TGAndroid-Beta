package defpackage;
public final class cy9 {
    public final byte a;
    public final k59 b;

    public cy9(k59 k59Var, byte b) {
        this.a = b;
        this.b = k59Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        k59 k59Var = this.b;
        switch (b) {
            case 0:
                ((c0a) k59Var.b).i.post(new sz9(k59Var, exc, (byte) 0));
                return;
            default:
                ((c0a) k59Var.b).i.post(new sz9(k59Var, exc, (byte) 1));
                return;
        }
    }
}
