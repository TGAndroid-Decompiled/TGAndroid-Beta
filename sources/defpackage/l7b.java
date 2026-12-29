package defpackage;
public final class l7b implements lc4, bua {
    public final byte a;
    public final l9b b;

    public l7b(l9b l9bVar, byte b) {
        this.a = b;
        this.b = l9bVar;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        byte b = this.a;
        l9b l9bVar = this.b;
        switch (b) {
            case 0:
                l9bVar.A1();
                return;
            case 1:
                l9bVar.A1();
                return;
            default:
                l9bVar.a0.setAlpha(f);
                return;
        }
    }

    @Override
    public final void V(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final int b() {
        return this.b.e0;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
