package defpackage;
public final class u3d implements zmc {
    public final byte a;
    public final z3d b;

    public u3d(z3d z3dVar, byte b) {
        this.a = b;
        this.b = z3dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        z3d z3dVar = this.b;
        switch (b) {
            case 0:
                z3dVar.i0((zmc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    m41.b0(z3dVar).f0(str, false);
                    return;
                }
                e41 I = m41.b0(z3dVar).I(2131623990, ii6.M0(2131742741, null), ii6.M0(2131742739, null));
                I.j = 5000;
                I.j();
                z3dVar.a.h3.O(true);
                return;
            default:
                z3dVar.f0((Boolean) obj);
                return;
        }
    }
}
