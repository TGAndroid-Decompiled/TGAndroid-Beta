package defpackage;
public final class jia extends xo {
    public final byte c;
    public final ija d;

    public jia(ija ijaVar, byte b) {
        this.c = b;
        this.d = ijaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        ija ijaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return ijaVar.y1.J;
            case 1:
                fja fjaVar = ijaVar.D1;
                if (i != fjaVar.x && i != fjaVar.y && i != fjaVar.E && i != fjaVar.G && fjaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return ijaVar.z1.J;
        }
    }
}
