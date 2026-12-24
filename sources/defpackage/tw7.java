package defpackage;
public final class tw7 extends y13 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final vw7 e;
    public int f;

    public tw7(vw7 vw7Var, x13 x13Var) {
        super(x13Var);
        this.e = vw7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
