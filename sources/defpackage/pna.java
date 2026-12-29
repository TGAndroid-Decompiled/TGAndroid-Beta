package defpackage;
public final class pna extends kq {
    public final byte c;
    public final noa d;

    public pna(noa noaVar, byte b) {
        this.c = b;
        this.d = noaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        noa noaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return noaVar.B1.J;
            case 1:
                koa koaVar = noaVar.G1;
                if (i != koaVar.x && i != koaVar.y && i != koaVar.H && i != koaVar.J && koaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return noaVar.C1.J;
        }
    }
}
