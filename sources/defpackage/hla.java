package defpackage;
public final class hla extends xp {
    public final byte c;
    public final gma d;

    public hla(gma gmaVar, byte b) {
        this.c = b;
        this.d = gmaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        gma gmaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return gmaVar.y1.J;
            case 1:
                dma dmaVar = gmaVar.D1;
                if (i != dmaVar.x && i != dmaVar.y && i != dmaVar.E && i != dmaVar.G && dmaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return gmaVar.z1.J;
        }
    }
}
