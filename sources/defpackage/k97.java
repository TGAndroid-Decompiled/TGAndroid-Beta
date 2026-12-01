package defpackage;
public final class k97 implements Runnable {
    public final byte a;
    public final z97 b;

    public k97(z97 z97Var, byte b) {
        this.a = b;
        this.b = z97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z97 z97Var = this.b;
        switch (b) {
            case 0:
                z97Var.l();
                return;
            case 1:
                z97Var.getClass();
                lua.f(false);
                lua luaVar = z97Var.i0;
                if (luaVar != null) {
                    luaVar.b(z97Var.F);
                }
                gl.d3(new k97(z97Var, (byte) 0));
                return;
            case 2:
                lua.f(false);
                lua luaVar2 = z97Var.i0;
                if (luaVar2 != null) {
                    luaVar2.b(z97Var.F);
                }
                gl.d3(new k97(z97Var, (byte) 3));
                return;
            default:
                z97Var.k();
                return;
        }
    }
}
