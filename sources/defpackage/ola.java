package defpackage;
public final class ola extends xp {
    public final byte c;
    public final nma d;

    public ola(nma nmaVar, byte b) {
        this.c = b;
        this.d = nmaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        nma nmaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return nmaVar.y1.J;
            case 1:
                kma kmaVar = nmaVar.D1;
                if (i != kmaVar.x && i != kmaVar.y && i != kmaVar.E && i != kmaVar.G && kmaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return nmaVar.z1.J;
        }
    }
}
