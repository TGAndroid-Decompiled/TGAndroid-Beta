package defpackage;
public final class kia extends xo {
    public final byte c;
    public final jja d;

    public kia(jja jjaVar, byte b) {
        this.c = b;
        this.d = jjaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        jja jjaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return jjaVar.y1.J;
            case 1:
                gja gjaVar = jjaVar.D1;
                if (i != gjaVar.x && i != gjaVar.y && i != gjaVar.E && i != gjaVar.G && gjaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return jjaVar.z1.J;
        }
    }
}
