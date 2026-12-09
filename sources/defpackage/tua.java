package defpackage;
public final class tua extends hz2 {
    public Object a;
    public xp7 b;
    public Object c;
    public final wua d;
    public int e;

    public tua(wua wuaVar, gz2 gz2Var) {
        super(gz2Var);
        this.d = wuaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.c(null, this);
    }
}
