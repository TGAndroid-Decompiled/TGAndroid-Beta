package defpackage;
public final class m5b extends q13 {
    public Object a;
    public sx7 b;
    public Object c;
    public final p5b d;
    public int e;

    public m5b(p5b p5bVar, p13 p13Var) {
        super(p13Var);
        this.d = p5bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
