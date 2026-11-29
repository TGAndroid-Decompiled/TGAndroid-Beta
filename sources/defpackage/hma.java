package defpackage;
public final class hma extends gy2 {
    public ima a;
    public Object b;
    public final ima c;
    public int d;

    public hma(ima imaVar, gy2 gy2Var) {
        super(gy2Var);
        this.c = imaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
