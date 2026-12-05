package defpackage;
public final class q26 implements l38 {
    public final byte a;
    public final Object b;
    public final float c;

    public q26(Object obj, float f, byte b) {
        this.a = b;
        this.b = obj;
        this.c = f;
    }

    @Override
    public final void N(float f) {
        byte b = this.a;
        float f2 = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                dtb dtbVar = (dtb) obj;
                dtbVar.B0 = true;
                dtbVar.setBaseFontSize((int) (f2 * f));
                return;
            default:
                dtb dtbVar2 = (dtb) obj;
                dtbVar2.B0 = true;
                dtbVar2.setBaseFontSize((int) (f2 * f));
                return;
        }
    }

    @Override
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = ((dtb) this.b).getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = ((dtb) this.b).getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
