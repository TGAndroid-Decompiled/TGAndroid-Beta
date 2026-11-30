package defpackage;
public final class jma extends jx2 {
    public String a;
    public hma b;
    public Object c;
    public final kma d;
    public int e;

    public jma(kma kmaVar, ix2 ix2Var) {
        super(ix2Var);
        this.d = kmaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, null, this);
    }
}
