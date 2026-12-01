package defpackage;
public final class e72 implements phc {
    public final byte a;
    public final b82 b;
    public final int c;

    public e72(b82 b82Var, int i, byte b) {
        this.a = b;
        this.b = b82Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        b82 b82Var = this.b;
        switch (b) {
            case 0:
                b82Var.v0(i, (ll8) obj);
                return;
            default:
                b82Var.v0(i, new ql8((String) obj));
                return;
        }
    }
}
