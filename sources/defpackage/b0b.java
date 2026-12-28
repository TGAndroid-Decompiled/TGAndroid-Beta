package defpackage;
public final class b0b implements re {
    public final byte a;
    public final c3b b;

    public b0b(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                c3bVar.X1();
                return;
            case 1:
                cof.Y0(c3bVar.a, c3bVar.K0, c3bVar.getContext());
                return;
            default:
                c3bVar.X1();
                return;
        }
    }
}
