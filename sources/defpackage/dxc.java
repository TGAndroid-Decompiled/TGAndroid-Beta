package defpackage;
public final class dxc implements yt3 {
    public final byte a;
    public final jxc b;

    public dxc(jxc jxcVar, byte b) {
        this.a = b;
        this.b = jxcVar;
    }

    @Override
    public final void a(uua uuaVar, float f, float f2) {
        byte b = this.a;
        jxc jxcVar = this.b;
        switch (b) {
            case 0:
                jxcVar.c.setScaleX(f);
                jxcVar.c.setScaleY(f);
                return;
            default:
                jxcVar.Q = f2;
                return;
        }
    }
}
