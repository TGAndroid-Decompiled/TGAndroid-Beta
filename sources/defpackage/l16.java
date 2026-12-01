package defpackage;
public final class l16 implements o18 {
    public final byte a;
    public final Object b;
    public final float c;

    public l16(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override
    public final void F(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                xqb xqbVar = (xqb) obj;
                xqbVar.B0 = true;
                xqbVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                xqb xqbVar2 = (xqb) obj;
                xqbVar2.B0 = true;
                xqbVar2.setBaseFontSize((int) (f2 * f));
                return;
        }
    }

    @Override
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((xqb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((xqb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
