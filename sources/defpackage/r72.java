package defpackage;
public final class r72 implements pic {
    public final byte a;
    public final o82 b;
    public final int c;

    public r72(o82 o82Var, int i, byte b) {
        this.a = b;
        this.b = o82Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                o82Var.v0(i, (em8) obj);
                return;
            default:
                o82Var.v0(i, new jm8((String) obj));
                return;
        }
    }
}
