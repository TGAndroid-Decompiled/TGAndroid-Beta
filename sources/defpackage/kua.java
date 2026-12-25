package defpackage;
public final class kua implements Runnable {
    public final byte a;
    public final lua b;

    public kua(lua luaVar, byte b) {
        this.a = b;
        this.b = luaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lua luaVar = this.b;
        switch (b) {
            case 0:
                if (luaVar.x) {
                    luaVar.d();
                    return;
                }
                return;
            default:
                luaVar.invalidateSelf();
                return;
        }
    }
}
