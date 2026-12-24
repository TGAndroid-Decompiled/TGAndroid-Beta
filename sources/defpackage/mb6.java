package defpackage;
public final class mb6 implements zd8 {
    public final byte a;
    public final d6c b;
    public final float c;

    public mb6(d6c d6cVar, float f, byte b) {
        this.a = b;
        this.b = d6cVar;
        this.c = f;
    }

    @Override
    public final void K1(float f) {
        byte b = this.a;
        float f2 = this.c;
        d6c d6cVar = this.b;
        switch (b) {
            case 0:
                d6cVar.E0 = true;
                d6cVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                d6cVar.E0 = true;
                d6cVar.setBaseFontSize((int) (f2 * f));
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
