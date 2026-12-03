package defpackage;
public final class jfa extends xy2 {
    public Object a;
    public final kfa b;
    public int c;

    public jfa(kfa kfaVar, xy2 xy2Var) {
        super(xy2Var);
        this.b = kfaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
