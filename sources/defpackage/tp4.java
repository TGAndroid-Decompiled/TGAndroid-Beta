package defpackage;
public final class tp4 extends cz2 {
    public Throwable a;
    public Object b;
    public int c;

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.c |= Integer.MIN_VALUE;
        return eve.a(null, null, null, this);
    }
}
