package defpackage;
public final class nza implements td {
    public final byte a;
    public final m2b b;

    public nza(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.S1();
                return;
            case 1:
                wyc.O0(m2bVar.a, m2bVar.H0, m2bVar.getContext());
                return;
            default:
                m2bVar.S1();
                return;
        }
    }
}
