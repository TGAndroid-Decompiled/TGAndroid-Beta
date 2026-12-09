package defpackage;
public final class a46 implements a58 {
    public final byte a;
    public final gub b;
    public final float c;

    public a46(gub gubVar, float f, byte b) {
        this.a = b;
        this.b = gubVar;
        this.c = f;
    }

    @Override
    public final void Q(float f) {
        byte b = this.a;
        float f2 = this.c;
        gub gubVar = this.b;
        switch (b) {
            case 0:
                gubVar.B0 = true;
                gubVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                gubVar.B0 = true;
                gubVar.setBaseFontSize((int) (f2 * f));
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
