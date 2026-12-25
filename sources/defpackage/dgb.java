package defpackage;
public final class dgb implements fg4, o2b {
    public final byte a;
    public final eib b;

    public dgb(eib eibVar, byte b) {
        this.a = b;
        this.b = eibVar;
    }

    @Override
    public final int b() {
        return this.b.e0;
    }

    @Override
    public final void u0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        byte b = this.a;
        eib eibVar = this.b;
        switch (b) {
            case 0:
                eibVar.A1();
                return;
            case 1:
                eibVar.A1();
                return;
            default:
                eibVar.a0.setAlpha(f);
                return;
        }
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
