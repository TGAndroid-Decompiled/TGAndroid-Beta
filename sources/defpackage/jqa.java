package defpackage;
public final class jqa extends xy2 {
    public kqa a;
    public Object b;
    public final kqa c;
    public int d;

    public jqa(kqa kqaVar, xy2 xy2Var) {
        super(xy2Var);
        this.c = kqaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
