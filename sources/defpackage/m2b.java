package defpackage;
public final class m2b implements z94, spa {
    public final byte a;
    public final l4b b;

    public m2b(l4b l4bVar, byte b) {
        this.a = b;
        this.b = l4bVar;
    }

    @Override
    public final void D(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final int b() {
        return this.b.b0;
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        byte b = this.a;
        l4b l4bVar = this.b;
        switch (b) {
            case 0:
                l4bVar.r1();
                return;
            case 1:
                l4bVar.r1();
                return;
            default:
                l4bVar.X.setAlpha(f);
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
