package defpackage;
public final class rpc implements hc6, gc6 {
    public final hqc a;
    public final fi7 b;
    public final long c;
    public final int d;

    public rpc(hqc hqcVar, fi7 fi7Var, long j, int i) {
        this.a = hqcVar;
        this.b = fi7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        cn.g3(new npc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void j(Exception exc) {
        cn.g3(new ll7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
