package defpackage;
public final class tla extends kq {
    public final byte c;
    public final rma d;

    public tla(rma rmaVar, byte b) {
        this.c = b;
        this.d = rmaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        rma rmaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return rmaVar.B1.J;
            case 1:
                oma omaVar = rmaVar.G1;
                if (i != omaVar.x && i != omaVar.y && i != omaVar.H && i != omaVar.J && omaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return rmaVar.C1.J;
        }
    }
}
