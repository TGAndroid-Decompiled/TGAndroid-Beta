package defpackage;
public final class efb implements df4, a2b {
    public final byte a;
    public final fhb b;

    public efb(fhb fhbVar, byte b) {
        this.a = b;
        this.b = fhbVar;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        byte b = this.a;
        fhb fhbVar = this.b;
        switch (b) {
            case 0:
                fhbVar.A1();
                return;
            case 1:
                fhbVar.A1();
                return;
            default:
                fhbVar.a0.setAlpha(f);
                return;
        }
    }

    @Override
    public final int b() {
        return this.b.e0;
    }

    @Override
    public final void z0(float f, int i) {
        byte b = this.a;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
