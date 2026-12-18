package defpackage;
public final class iv7 extends w03 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final kv7 e;
    public int f;

    public iv7(kv7 kv7Var, v03 v03Var) {
        super(v03Var);
        this.e = kv7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
