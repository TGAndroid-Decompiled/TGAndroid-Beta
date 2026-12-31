package defpackage;
public final class uf4 extends ix2 {
    public vf4 a;
    public Object b;
    public Object c;
    public gg4 d;
    public Object e;
    public final vf4 f;
    public int h;

    public uf4(vf4 vf4Var, ix2 ix2Var) {
        super(ix2Var);
        this.f = vf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
