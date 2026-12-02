package defpackage;
public final class aja extends kp {
    public final byte c;
    public final zja d;

    public aja(zja zjaVar, byte b) {
        this.c = b;
        this.d = zjaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        zja zjaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return zjaVar.y1.J;
            case 1:
                wja wjaVar = zjaVar.D1;
                if (i != wjaVar.x && i != wjaVar.y && i != wjaVar.E && i != wjaVar.G && wjaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return zjaVar.z1.J;
        }
    }
}
