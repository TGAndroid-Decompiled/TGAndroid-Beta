package defpackage;
public final class gia extends xo {
    public final byte c;
    public final fja d;

    public gia(fja fjaVar, byte b) {
        this.c = b;
        this.d = fjaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        fja fjaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return fjaVar.y1.J;
            case 1:
                cja cjaVar = fjaVar.D1;
                if (i != cjaVar.x && i != cjaVar.y && i != cjaVar.E && i != cjaVar.G && cjaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return fjaVar.z1.J;
        }
    }
}
