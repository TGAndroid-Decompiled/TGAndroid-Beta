package defpackage;
public final class cxc implements zt3 {
    public final byte a;
    public final ixc b;

    public cxc(ixc ixcVar, byte b) {
        this.a = b;
        this.b = ixcVar;
    }

    @Override
    public final void a(tua tuaVar, float f, float f2) {
        byte b = this.a;
        ixc ixcVar = this.b;
        switch (b) {
            case 0:
                ixcVar.c.setScaleX(f);
                ixcVar.c.setScaleY(f);
                return;
            default:
                ixcVar.Q = f2;
                return;
        }
    }
}
