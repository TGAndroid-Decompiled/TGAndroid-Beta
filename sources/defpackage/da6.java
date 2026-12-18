package defpackage;
public final class da6 implements kc8 {
    public final byte a;
    public final b4c b;
    public final float c;

    public da6(b4c b4cVar, float f, byte b) {
        this.a = b;
        this.b = b4cVar;
        this.c = f;
    }

    @Override
    public final void d1(float f) {
        byte b = this.a;
        float f2 = this.c;
        b4c b4cVar = this.b;
        switch (b) {
            case 0:
                b4cVar.E0 = true;
                b4cVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                b4cVar.E0 = true;
                b4cVar.setBaseFontSize((int) (f2 * f));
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
