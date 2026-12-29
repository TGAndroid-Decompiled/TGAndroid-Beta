package defpackage;
public final class i56 implements s78 {
    public final byte a;
    public final pje b;
    public final float c;

    public i56(pje pjeVar, float f, byte b) {
        this.a = b;
        this.b = pjeVar;
        this.c = f;
    }

    @Override
    public final void I0(float f) {
        byte b = this.a;
        float f2 = this.c;
        pje pjeVar = this.b;
        switch (b) {
            case 0:
                pjeVar.E0 = true;
                pjeVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                pjeVar.E0 = true;
                pjeVar.setBaseFontSize((int) (f2 * f));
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
