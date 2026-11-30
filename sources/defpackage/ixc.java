package defpackage;
public final class ixc implements ngc {
    public final byte a;
    public final nxc b;

    public ixc(nxc nxcVar, byte b) {
        this.a = b;
        this.b = nxcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nxc nxcVar = this.b;
        switch (b) {
            case 0:
                nxcVar.g0((ngc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    e31.b0(nxcVar).f0(str, false);
                    return;
                }
                w21 I = e31.b0(nxcVar).I(2131623990, xd6.M0(2131742831, null), xd6.M0(2131742829, null));
                I.j = 5000;
                I.j();
                nxcVar.a.g3.O(true);
                return;
            default:
                nxcVar.d0((Boolean) obj);
                return;
        }
    }
}
