package defpackage;
public final class jb6 implements zc8 {
    public final byte a;
    public final w4c b;
    public final float c;

    public jb6(w4c w4cVar, float f, byte b) {
        this.a = b;
        this.b = w4cVar;
        this.c = f;
    }

    @Override
    public final void J1(float f) {
        byte b = this.a;
        float f2 = this.c;
        w4c w4cVar = this.b;
        switch (b) {
            case 0:
                w4cVar.E0 = true;
                w4cVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                w4cVar.E0 = true;
                w4cVar.setBaseFontSize((int) (f2 * f));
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
