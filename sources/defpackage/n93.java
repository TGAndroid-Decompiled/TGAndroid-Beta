package defpackage;
public final class n93 extends gy2 {
    public w93 a;
    public int b;
    public Object c;
    public final w93 d;
    public int e;

    public n93(w93 w93Var, gy2 gy2Var) {
        super(gy2Var);
        this.d = w93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.f(this);
    }
}
