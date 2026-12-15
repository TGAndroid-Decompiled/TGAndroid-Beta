package defpackage;
public final class d47 implements q47 {
    public final byte a;
    public final r47 b;
    public final long c;

    public d47(r47 r47Var, long j, byte b) {
        this.a = b;
        this.b = r47Var;
        this.c = j;
    }

    @Override
    public final void a(x27 x27Var) {
        byte b = this.a;
        long j = this.c;
        r47 r47Var = this.b;
        switch (b) {
            case 0:
                a47 a47Var = r47Var.j;
                a47Var.t();
                a47Var.t.W((int) j);
                return;
            default:
                a47 a47Var2 = r47Var.j;
                a47Var2.t();
                a47Var2.t.g(j);
                return;
        }
    }
}
