package defpackage;
public final class t1b implements vd {
    public final byte a;
    public final v4b b;

    public t1b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.U1();
                return;
            case 1:
                m1d.P0(v4bVar.a, v4bVar.H0, v4bVar.getContext());
                return;
            default:
                v4bVar.U1();
                return;
        }
    }
}
