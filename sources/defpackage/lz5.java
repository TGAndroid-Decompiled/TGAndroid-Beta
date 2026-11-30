package defpackage;
public final class lz5 implements cz7 {
    public final byte a;
    public final Object b;
    public final float c;

    public lz5(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override
    public final void G(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                hob hobVar = (hob) obj;
                hobVar.B0 = true;
                hobVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                hob hobVar2 = (hob) obj;
                hobVar2.B0 = true;
                hobVar2.setBaseFontSize((int) (f2 * f));
                return;
        }
    }

    @Override
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((hob) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((hob) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
