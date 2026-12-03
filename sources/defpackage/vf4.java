package defpackage;
public final class vf4 extends xy2 {
    public wf4 a;
    public Object b;
    public Object c;
    public hg4 d;
    public Object e;
    public final wf4 f;
    public int h;

    public vf4(wf4 wf4Var, xy2 xy2Var) {
        super(xy2Var);
        this.f = wf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
