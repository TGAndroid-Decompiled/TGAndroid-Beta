package defpackage;
public final class aee extends xq {
    public final byte c;
    public final cee d;
    public final we4 e;

    public aee(cee ceeVar, we4 we4Var, byte b) {
        this.c = b;
        this.d = ceeVar;
        this.e = we4Var;
    }

    @Override
    public final int i(int i) {
        int i2;
        int i3;
        byte b = this.c;
        cee ceeVar = this.d;
        we4 we4Var = this.e;
        switch (b) {
            case 0:
                zde zdeVar = (zde) we4Var;
                wde wdeVar = ceeVar.j3;
                if (wdeVar == null) {
                    return zdeVar.J;
                }
                lce G = wdeVar.G(i);
                if (G != null && (i2 = G.v) != -1) {
                    return i2;
                }
                return zdeVar.J;
            default:
                zde zdeVar2 = (zde) we4Var;
                wde wdeVar2 = ceeVar.j3;
                if (wdeVar2 == null) {
                    return zdeVar2.J;
                }
                lce G2 = wdeVar2.G(i);
                if (G2 != null && (i3 = G2.v) != -1) {
                    return i3;
                }
                return zdeVar2.J;
        }
    }
}
