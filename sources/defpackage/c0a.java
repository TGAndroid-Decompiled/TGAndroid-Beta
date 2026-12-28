package defpackage;
public final class c0a extends vy2 {
    public ewf a;
    public oq7 b;
    public Object c;
    public final ewf d;
    public int e;

    public c0a(ewf ewfVar, vy2 vy2Var) {
        super(vy2Var);
        this.d = ewfVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.C(this);
    }
}
