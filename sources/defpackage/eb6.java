package defpackage;
public final class eb6 implements ud8 {
    public final byte a;
    public final hpd b;
    public final float c;

    public eb6(hpd hpdVar, float f, byte b) {
        this.a = b;
        this.b = hpdVar;
        this.c = f;
    }

    @Override
    public final void N1(float f) {
        byte b = this.a;
        float f2 = this.c;
        hpd hpdVar = this.b;
        switch (b) {
            case 0:
                hpdVar.E0 = true;
                hpdVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                hpdVar.E0 = true;
                hpdVar.setBaseFontSize((int) (f2 * f));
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
