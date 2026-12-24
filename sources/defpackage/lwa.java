package defpackage;
public final class lwa extends zq {
    public final byte c;
    public final jxa d;

    public lwa(jxa jxaVar, byte b) {
        this.c = b;
        this.d = jxaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        jxa jxaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return jxaVar.B1.J;
            case 1:
                gxa gxaVar = jxaVar.G1;
                if (i != gxaVar.x && i != gxaVar.y && i != gxaVar.H && i != gxaVar.J && gxaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return jxaVar.C1.J;
        }
    }
}
