package defpackage;
public final class qye implements gz3 {
    public final byte a;
    public final vye b;

    public qye(vye vyeVar, byte b) {
        this.a = b;
        this.b = vyeVar;
    }

    @Override
    public final void a(z8b z8bVar, float f, float f2) {
        byte b = this.a;
        vye vyeVar = this.b;
        switch (b) {
            case 0:
                vyeVar.c.setScaleX(f);
                vyeVar.c.setScaleY(f);
                return;
            default:
                vyeVar.T = f2;
                return;
        }
    }
}
