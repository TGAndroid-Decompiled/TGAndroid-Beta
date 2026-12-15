package defpackage;
public final class vma extends yp {
    public final byte c;
    public final una d;

    public vma(una unaVar, byte b) {
        this.c = b;
        this.d = unaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        una unaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return unaVar.y1.J;
            case 1:
                rna rnaVar = unaVar.D1;
                if (i != rnaVar.x && i != rnaVar.y && i != rnaVar.E && i != rnaVar.G && rnaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return unaVar.z1.J;
        }
    }
}
