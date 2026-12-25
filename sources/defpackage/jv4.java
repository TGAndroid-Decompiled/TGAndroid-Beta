package defpackage;
public final class jv4 extends w13 {
    public Throwable a;
    public Object b;
    public int c;

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return caf.a(null, null, null, this);
    }
}
