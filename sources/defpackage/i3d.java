package defpackage;
public final class i3d implements qmc {
    public final byte a;
    public final n3d b;

    public i3d(n3d n3dVar, byte b) {
        this.a = b;
        this.b = n3dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        n3d n3dVar = this.b;
        switch (b) {
            case 0:
                n3dVar.i0((qmc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    m41.b0(n3dVar).f0(str, false);
                    return;
                }
                e41 I = m41.b0(n3dVar).I(2131623990, fi6.M0(2131742741, null), fi6.M0(2131742739, null));
                I.j = 5000;
                I.j();
                n3dVar.a.h3.O(true);
                return;
            default:
                n3dVar.f0((Boolean) obj);
                return;
        }
    }
}
