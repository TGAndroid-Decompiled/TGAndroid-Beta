package defpackage;
public final class dwa extends xq {
    public final byte c;
    public final bxa d;

    public dwa(bxa bxaVar, byte b) {
        this.c = b;
        this.d = bxaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        bxa bxaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return bxaVar.B1.J;
            case 1:
                ywa ywaVar = bxaVar.G1;
                if (i != ywaVar.x && i != ywaVar.y && i != ywaVar.H && i != ywaVar.J && ywaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return bxaVar.C1.J;
        }
    }
}
