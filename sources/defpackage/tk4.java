package defpackage;
public final class tk4 extends w03 {
    public uk4 a;
    public Object b;
    public Object c;
    public fl4 d;
    public Object e;
    public final uk4 f;
    public int h;

    public tk4(uk4 uk4Var, w03 w03Var) {
        super(w03Var);
        this.f = uk4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
