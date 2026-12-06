package defpackage;
public final class ska extends qp {
    public final byte c;
    public final qla d;

    public ska(qla qlaVar, byte b) {
        this.c = b;
        this.d = qlaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        qla qlaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return qlaVar.y1.J;
            case 1:
                nla nlaVar = qlaVar.D1;
                if (i != nlaVar.x && i != nlaVar.y && i != nlaVar.E && i != nlaVar.G && nlaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return qlaVar.z1.J;
        }
    }
}
