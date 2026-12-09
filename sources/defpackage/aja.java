package defpackage;
public final class aja extends hz2 {
    public Object a;
    public final bja b;
    public int c;

    public aja(bja bjaVar, hz2 hz2Var) {
        super(hz2Var);
        this.b = bjaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
