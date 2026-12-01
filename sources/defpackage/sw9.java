package defpackage;
public final class sw9 extends ey2 {
    public sda a;
    public jn7 b;
    public Object c;
    public final sda d;
    public int e;

    public sw9(sda sdaVar, ey2 ey2Var) {
        super(ey2Var);
        this.d = sdaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.E(this);
    }
}
