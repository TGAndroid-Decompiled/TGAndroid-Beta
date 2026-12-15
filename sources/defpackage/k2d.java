package defpackage;
public final class k2d implements rv3 {
    public final byte a;
    public final q2d b;

    public k2d(q2d q2dVar, byte b) {
        this.a = b;
        this.b = q2dVar;
    }

    @Override
    public final void a(nza nzaVar, float f, float f2) {
        byte b = this.a;
        q2d q2dVar = this.b;
        switch (b) {
            case 0:
                q2dVar.c.setScaleX(f);
                q2dVar.c.setScaleY(f);
                return;
            default:
                q2dVar.Q = f2;
                return;
        }
    }
}
