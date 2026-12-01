package defpackage;
public final class m16 implements n18 {
    public final byte a;
    public final Object b;
    public final float c;

    public m16(Object obj, float f, byte b) {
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
                vqb vqbVar = (vqb) obj;
                vqbVar.B0 = true;
                vqbVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                vqb vqbVar2 = (vqb) obj;
                vqbVar2.B0 = true;
                vqbVar2.setBaseFontSize((int) (f2 * f));
                return;
        }
    }

    @Override
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((vqb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((vqb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
