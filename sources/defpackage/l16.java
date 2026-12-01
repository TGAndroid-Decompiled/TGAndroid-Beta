package defpackage;
public final class l16 implements k18 {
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
                sqb sqbVar = (sqb) obj;
                sqbVar.B0 = true;
                sqbVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                sqb sqbVar2 = (sqb) obj;
                sqbVar2.B0 = true;
                sqbVar2.setBaseFontSize((int) (f2 * f));
                return;
        }
    }

    @Override
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((sqb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((sqb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
