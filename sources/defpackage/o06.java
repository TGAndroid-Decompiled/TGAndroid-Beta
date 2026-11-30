package defpackage;
public final class o06 implements j08 {
    public final byte a;
    public final Object b;
    public final float c;

    public o06(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override
    public final void E(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                ppb ppbVar = (ppb) obj;
                ppbVar.B0 = true;
                ppbVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                ppb ppbVar2 = (ppb) obj;
                ppbVar2.B0 = true;
                ppbVar2.setBaseFontSize((int) (f2 * f));
                return;
        }
    }

    @Override
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((ppb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((ppb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
