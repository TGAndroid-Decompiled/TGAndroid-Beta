package defpackage;
public final class p0d implements cv3 {
    public final byte a;
    public final v0d b;

    public p0d(v0d v0dVar, byte b) {
        this.a = b;
        this.b = v0dVar;
    }

    @Override
    public final void a(fya fyaVar, float f, float f2) {
        byte b = this.a;
        v0d v0dVar = this.b;
        switch (b) {
            case 0:
                v0dVar.c.setScaleX(f);
                v0dVar.c.setScaleY(f);
                return;
            default:
                v0dVar.Q = f2;
                return;
        }
    }
}
