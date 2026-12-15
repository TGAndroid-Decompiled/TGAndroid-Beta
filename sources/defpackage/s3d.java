package defpackage;
public final class s3d implements xmc {
    public final byte a;
    public final x3d b;

    public s3d(x3d x3dVar, byte b) {
        this.a = b;
        this.b = x3dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x3d x3dVar = this.b;
        switch (b) {
            case 0:
                x3dVar.i0((xmc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    m41.b0(x3dVar).f0(str, false);
                    return;
                }
                e41 I = m41.b0(x3dVar).I(2131623990, hi6.M0(2131742741, null), hi6.M0(2131742739, null));
                I.j = 5000;
                I.j();
                x3dVar.a.h3.O(true);
                return;
            default:
                x3dVar.f0((Boolean) obj);
                return;
        }
    }
}
