package defpackage;
public final class v26 implements s38 {
    public final byte a;
    public final Object b;
    public final float c;

    public v26(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override
    public final void O(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                ktb ktbVar = (ktb) obj;
                ktbVar.B0 = true;
                ktbVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                ktb ktbVar2 = (ktb) obj;
                ktbVar2.B0 = true;
                ktbVar2.setBaseFontSize((int) (f2 * f));
                return;
        }
    }

    @Override
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((ktb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((ktb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
