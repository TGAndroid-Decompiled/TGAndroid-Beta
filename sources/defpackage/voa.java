package defpackage;
public final class voa extends yp {
    public final byte c;
    public final tpa d;

    public voa(tpa tpaVar, byte b) {
        this.c = b;
        this.d = tpaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        tpa tpaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return tpaVar.y1.J;
            case 1:
                qpa qpaVar = tpaVar.D1;
                if (i != qpaVar.x && i != qpaVar.y && i != qpaVar.E && i != qpaVar.G && qpaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return tpaVar.z1.J;
        }
    }
}
