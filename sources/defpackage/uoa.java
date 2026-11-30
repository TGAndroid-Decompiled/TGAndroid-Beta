package defpackage;
public final class uoa extends jx2 {
    public hl7 a;
    public boolean b;
    public Object c;
    public final woa d;
    public int e;

    public uoa(woa woaVar, ix2 ix2Var) {
        super(ix2Var);
        this.d = woaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
