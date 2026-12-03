package defpackage;
public final class h26 implements e28 {
    public final byte a;
    public final Object b;
    public final float c;

    public h26(Object obj, float f, byte b) {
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
                qrb qrbVar = (qrb) obj;
                qrbVar.B0 = true;
                qrbVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                qrb qrbVar2 = (qrb) obj;
                qrbVar2.B0 = true;
                qrbVar2.setBaseFontSize((int) (f2 * f));
                return;
        }
    }

    @Override
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((qrb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((qrb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
