package defpackage;
public final class j0b implements vd {
    public final byte a;
    public final h3b b;

    public j0b(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                h3bVar.S1();
                return;
            case 1:
                ozc.O0(h3bVar.a, h3bVar.H0, h3bVar.getContext());
                return;
            default:
                h3bVar.S1();
                return;
        }
    }
}
