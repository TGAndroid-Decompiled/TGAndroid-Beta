package defpackage;
public final class s4b implements sa4, pra {
    public final byte a;
    public final t6b b;

    public s4b(t6b t6bVar, byte b) {
        this.a = b;
        this.b = t6bVar;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        byte b = this.a;
        t6b t6bVar = this.b;
        switch (b) {
            case 0:
                t6bVar.s1();
                return;
            case 1:
                t6bVar.s1();
                return;
            default:
                t6bVar.X.setAlpha(f);
                return;
        }
    }

    @Override
    public final void J(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final int c() {
        return this.b.b0;
    }

    private final void a(float f, int i) {
    }

    private final void b(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
