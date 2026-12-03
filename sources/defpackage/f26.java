package defpackage;
public final class f26 implements d28 {
    public final byte a;
    public final Object b;
    public final float c;

    public f26(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override
    public final void M(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                prb prbVar = (prb) obj;
                prbVar.B0 = true;
                prbVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                prb prbVar2 = (prb) obj;
                prbVar2.B0 = true;
                prbVar2.setBaseFontSize((int) (f2 * f));
                return;
        }
    }

    @Override
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((prb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((prb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
