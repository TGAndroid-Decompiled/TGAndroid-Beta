package defpackage;
public final class i2d implements qv3 {
    public final byte a;
    public final o2d b;

    public i2d(o2d o2dVar, byte b) {
        this.a = b;
        this.b = o2dVar;
    }

    @Override
    public final void a(mza mzaVar, float f, float f2) {
        byte b = this.a;
        o2d o2dVar = this.b;
        switch (b) {
            case 0:
                o2dVar.c.setScaleX(f);
                o2dVar.c.setScaleY(f);
                return;
            default:
                o2dVar.Q = f2;
                return;
        }
    }
}
