package defpackage;
public final class h56 implements a68 {
    public final byte a;
    public final tge b;
    public final float c;

    public h56(tge tgeVar, float f, byte b) {
        this.a = b;
        this.b = tgeVar;
        this.c = f;
    }

    @Override
    public final void K0(float f) {
        byte b = this.a;
        float f2 = this.c;
        tge tgeVar = this.b;
        switch (b) {
            case 0:
                tgeVar.E0 = true;
                tgeVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                tgeVar.E0 = true;
                tgeVar.setBaseFontSize((int) (f2 * f));
                return;
        }
    }

    @Override
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = this.b.getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = this.b.getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
