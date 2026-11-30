package defpackage;
public final class k83 extends jx2 {
    public x83 a;
    public hl7 b;
    public Object c;
    public final x83 d;
    public int e;

    public k83(x83 x83Var, jx2 jx2Var) {
        super(jx2Var);
        this.d = x83Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(this);
    }
}
