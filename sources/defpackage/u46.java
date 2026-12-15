package defpackage;
public final class u46 implements q58 {
    public final byte a;
    public final pvb b;
    public final float c;

    public u46(pvb pvbVar, float f, byte b) {
        this.a = b;
        this.b = pvbVar;
        this.c = f;
    }

    @Override
    public final void K1(float f) {
        byte b = this.a;
        float f2 = this.c;
        pvb pvbVar = this.b;
        switch (b) {
            case 0:
                pvbVar.B0 = true;
                pvbVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                pvbVar.B0 = true;
                pvbVar.setBaseFontSize((int) (f2 * f));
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
