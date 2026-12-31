package defpackage;
public final class rt0 extends z77 {
    public trc D3;
    public final boolean E3;
    public final pmb F3;

    public rt0(int i, thc thcVar, boolean z, pmb pmbVar) {
        super(i, thcVar, true, true);
        this.E3 = z;
        this.F3 = pmbVar;
    }

    @Override
    public final trc H0() {
        if (this.E3) {
            trc trcVar = this.D3;
            if (trcVar == null) {
                trc n = q9g.n(q9g.w(this.K1, this.F3));
                this.D3 = n;
                return n;
            }
            return trcVar;
        }
        return super.H0();
    }

    @Override
    public final boolean b4() {
        return false;
    }

    @Override
    public final boolean c4() {
        return false;
    }
}
