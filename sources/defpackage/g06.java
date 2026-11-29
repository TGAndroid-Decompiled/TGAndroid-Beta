package defpackage;
public final class g06 implements oz7 {
    public final byte a;
    public final Object b;
    public final float c;

    public g06(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override
    public final void A(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                tob tobVar = (tob) obj;
                tobVar.B0 = true;
                tobVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                tob tobVar2 = (tob) obj;
                tobVar2.B0 = true;
                tobVar2.setBaseFontSize((int) (f2 * f));
                return;
        }
    }

    @Override
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((tob) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((tob) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
