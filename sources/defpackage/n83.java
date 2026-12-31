package defpackage;
public final class n83 extends ix2 {
    public a93 a;
    public on7 b;
    public Object c;
    public final a93 d;
    public int e;

    public n83(a93 a93Var, ix2 ix2Var) {
        super(ix2Var);
        this.d = a93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.b(this);
    }
}
