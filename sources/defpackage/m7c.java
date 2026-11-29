package defpackage;
public final class m7c implements b16, a16 {
    public final b8c a;
    public final s67 b;
    public final long c;
    public final int d;

    public m7c(b8c b8cVar, s67 s67Var, long j, int i) {
        this.a = b8cVar;
        this.b = s67Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        hm.c3(new i7c(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void n(Exception exc) {
        hm.c3(new u97(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
