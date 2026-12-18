package defpackage;
public final class osc extends zp {
    public final byte c;
    public final qsc d;
    public final zd4 e;

    public osc(qsc qscVar, zd4 zd4Var, byte b) {
        this.c = b;
        this.d = qscVar;
        this.e = zd4Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        qsc qscVar = this.d;
        zd4 zd4Var = this.e;
        switch (b) {
            case 0:
                nsc nscVar = (nsc) zd4Var;
                ksc kscVar = qscVar.k3;
                if (kscVar == null) {
                    return nscVar.J;
                }
                zqc G = kscVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return nscVar.J;
            default:
                nsc nscVar2 = (nsc) zd4Var;
                ksc kscVar2 = qscVar.k3;
                if (kscVar2 == null) {
                    return nscVar2.J;
                }
                zqc G2 = kscVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return nscVar2.J;
        }
    }
}
