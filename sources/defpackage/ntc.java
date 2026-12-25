package defpackage;
public final class ntc extends zq {
    public final byte c;
    public final ptc d;
    public final bf4 e;

    public ntc(ptc ptcVar, bf4 bf4Var, byte b) {
        this.c = b;
        this.d = ptcVar;
        this.e = bf4Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        ptc ptcVar = this.d;
        bf4 bf4Var = this.e;
        switch (b) {
            case 0:
                mtc mtcVar = (mtc) bf4Var;
                jtc jtcVar = ptcVar.j3;
                if (jtcVar == null) {
                    return mtcVar.J;
                }
                yrc G = jtcVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return mtcVar.J;
            default:
                mtc mtcVar2 = (mtc) bf4Var;
                jtc jtcVar2 = ptcVar.j3;
                if (jtcVar2 == null) {
                    return mtcVar2.J;
                }
                yrc G2 = jtcVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return mtcVar2.J;
        }
    }
}
