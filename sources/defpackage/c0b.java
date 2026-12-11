package defpackage;
public final class c0b implements ud {
    public final byte a;
    public final d3b b;

    public c0b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.U1();
                return;
            case 1:
                hzc.P0(d3bVar.a, d3bVar.H0, d3bVar.getContext());
                return;
            default:
                d3bVar.U1();
                return;
        }
    }
}
