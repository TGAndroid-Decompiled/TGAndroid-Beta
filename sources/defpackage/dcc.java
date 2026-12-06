package defpackage;
public final class dcc implements q36, p36 {
    public final tcc a;
    public final k97 b;
    public final long c;
    public final int d;

    public dcc(tcc tccVar, k97 k97Var, long j, int i) {
        this.a = tccVar;
        this.b = k97Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        ul.e3(new zbc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void n(Exception exc) {
        ul.e3(new nc7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
