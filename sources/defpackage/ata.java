package defpackage;
public final class ata extends rz2 {
    public bta a;
    public Object b;
    public final bta c;
    public int d;

    public ata(bta btaVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = btaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
