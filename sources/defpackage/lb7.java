package defpackage;
public final class lb7 implements zb7 {
    public final byte a;
    public final ac7 b;
    public final long c;

    public lb7(ac7 ac7Var, long j, byte b) {
        this.a = b;
        this.b = ac7Var;
        this.c = j;
    }

    @Override
    public final void a(ha7 ha7Var) {
        byte b = this.a;
        long j = this.c;
        ac7 ac7Var = this.b;
        switch (b) {
            case 0:
                ib7 ib7Var = ac7Var.j;
                ib7Var.t();
                ib7Var.t.W((int) j);
                return;
            default:
                ib7 ib7Var2 = ac7Var.j;
                ib7Var2.t();
                ib7Var2.t.c(j);
                return;
        }
    }
}
