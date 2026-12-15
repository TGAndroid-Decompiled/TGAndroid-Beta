package defpackage;
public final class r1b implements vd {
    public final byte a;
    public final t4b b;

    public r1b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.U1();
                return;
            case 1:
                k1d.P0(t4bVar.a, t4bVar.H0, t4bVar.getContext());
                return;
            default:
                t4bVar.U1();
                return;
        }
    }
}
