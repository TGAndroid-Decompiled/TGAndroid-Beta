package defpackage;
public final class qh0 implements ph0 {
    public final lua a;

    public qh0(lua luaVar) {
        this.a = luaVar;
    }

    @Override
    public final void a(mv2 mv2Var) {
        boolean c = mv2Var.c();
        lua luaVar = this.a;
        if (c) {
            luaVar.j(null, luaVar.E);
            return;
        }
        lv8 lv8Var = luaVar.u;
        if (lv8Var != null) {
            ((j65) lv8Var.b).onConnectionFailed(mv2Var);
        }
    }
}
