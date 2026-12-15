package defpackage;
public final class n2d implements rv3 {
    public final byte a;
    public final t2d b;

    public n2d(t2d t2dVar, byte b) {
        this.a = b;
        this.b = t2dVar;
    }

    @Override
    public final void a(pza pzaVar, float f, float f2) {
        byte b = this.a;
        t2d t2dVar = this.b;
        switch (b) {
            case 0:
                t2dVar.c.setScaleX(f);
                t2dVar.c.setScaleY(f);
                return;
            default:
                t2dVar.Q = f2;
                return;
        }
    }
}
