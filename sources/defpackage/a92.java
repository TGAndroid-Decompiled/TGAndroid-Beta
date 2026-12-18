package defpackage;
public final class a92 implements yvc {
    public final byte a;
    public final y92 b;
    public final int c;

    public a92(y92 y92Var, int i, byte b) {
        this.a = b;
        this.b = y92Var;
        this.c = i;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        y92 y92Var = this.b;
        switch (b) {
            case 0:
                y92Var.v0(i, (nw8) obj);
                return;
            default:
                y92Var.v0(i, new sw8((String) obj));
                return;
        }
    }
}
