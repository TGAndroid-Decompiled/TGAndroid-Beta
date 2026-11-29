package defpackage;
public final class fga extends yp {
    public final byte c;
    public final dha d;

    public fga(dha dhaVar, byte b) {
        this.c = b;
        this.d = dhaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        dha dhaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return dhaVar.C1.J;
            case 1:
                aha ahaVar = dhaVar.H1;
                if (i != ahaVar.x && i != ahaVar.y && i != ahaVar.E && i != ahaVar.G && ahaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return dhaVar.D1.J;
        }
    }
}
