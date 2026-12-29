package defpackage;
public final class r72 implements ubf {
    public final byte a;
    public final p82 b;
    public final int c;

    public r72(p82 p82Var, int i, byte b) {
        this.a = b;
        this.b = p82Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        p82 p82Var = this.b;
        switch (b) {
            case 0:
                p82Var.w0(i, (dr8) obj);
                return;
            default:
                p82Var.w0(i, new ir8((String) obj));
                return;
        }
    }
}
