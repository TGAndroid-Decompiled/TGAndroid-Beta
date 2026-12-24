package defpackage;
public final class l56 implements n78 {
    public final byte a;
    public final hyb b;
    public final float c;

    public l56(hyb hybVar, float f, byte b) {
        this.a = b;
        this.b = hybVar;
        this.c = f;
    }

    @Override
    public final void Y1(float f) {
        byte b = this.a;
        float f2 = this.c;
        hyb hybVar = this.b;
        switch (b) {
            case 0:
                hybVar.B0 = true;
                hybVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                hybVar.B0 = true;
                hybVar.setBaseFontSize((int) (f2 * f));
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
