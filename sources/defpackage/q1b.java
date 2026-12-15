package defpackage;
public final class q1b implements vd {
    public final byte a;
    public final s4b b;

    public q1b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.U1();
                return;
            case 1:
                i1d.P0(s4bVar.a, s4bVar.H0, s4bVar.getContext());
                return;
            default:
                s4bVar.U1();
                return;
        }
    }
}
