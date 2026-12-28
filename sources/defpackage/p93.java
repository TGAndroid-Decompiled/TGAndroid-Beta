package defpackage;
public final class p93 extends vy2 {
    public ewf a;
    public Object b;
    public final ewf c;
    public int d;

    public p93(ewf ewfVar, vy2 vy2Var) {
        super(vy2Var);
        this.c = ewfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.f(this);
    }
}
