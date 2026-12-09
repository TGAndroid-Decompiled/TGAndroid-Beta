package defpackage;
public final class uua extends hz2 {
    public xp7 a;
    public boolean b;
    public Object c;
    public final wua d;
    public int e;

    public uua(wua wuaVar, gz2 gz2Var) {
        super(gz2Var);
        this.d = wuaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.e(null, this);
    }
}
