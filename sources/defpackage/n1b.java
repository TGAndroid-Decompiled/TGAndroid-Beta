package defpackage;
public final class n1b implements vd {
    public final byte a;
    public final p4b b;

    public n1b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.U1();
                return;
            case 1:
                z0d.P0(p4bVar.a, p4bVar.H0, p4bVar.getContext());
                return;
            default:
                p4bVar.U1();
                return;
        }
    }
}
