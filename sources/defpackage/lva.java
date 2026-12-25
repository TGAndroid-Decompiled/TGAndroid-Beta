package defpackage;
public final class lva extends zq {
    public final byte c;
    public final jwa d;

    public lva(jwa jwaVar, byte b) {
        this.c = b;
        this.d = jwaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        jwa jwaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return jwaVar.B1.J;
            case 1:
                gwa gwaVar = jwaVar.G1;
                if (i != gwaVar.x && i != gwaVar.y && i != gwaVar.H && i != gwaVar.J && gwaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return jwaVar.C1.J;
        }
    }
}
