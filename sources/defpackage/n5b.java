package defpackage;
public final class n5b extends q13 {
    public sx7 a;
    public boolean b;
    public Object c;
    public final p5b d;
    public int e;

    public n5b(p5b p5bVar, p13 p13Var) {
        super(p13Var);
        this.d = p5bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
