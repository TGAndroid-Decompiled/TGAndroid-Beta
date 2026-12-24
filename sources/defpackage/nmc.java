package defpackage;
public final class nmc extends yp {
    public final byte c;
    public final pmc d;
    public final ma4 e;

    public nmc(pmc pmcVar, ma4 ma4Var, byte b) {
        this.c = b;
        this.d = pmcVar;
        this.e = ma4Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        pmc pmcVar = this.d;
        ma4 ma4Var = this.e;
        switch (b) {
            case 0:
                mmc mmcVar = (mmc) ma4Var;
                jmc jmcVar = pmcVar.g3;
                if (jmcVar == null) {
                    return mmcVar.J;
                }
                ykc G = jmcVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return mmcVar.J;
            default:
                mmc mmcVar2 = (mmc) ma4Var;
                jmc jmcVar2 = pmcVar.g3;
                if (jmcVar2 == null) {
                    return mmcVar2.J;
                }
                ykc G2 = jmcVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return mmcVar2.J;
        }
    }
}
