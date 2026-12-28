package defpackage;
public final class s5b implements kc4, isa {
    public final byte a;
    public final s7b b;

    public s5b(s7b s7bVar, byte b) {
        this.a = b;
        this.b = s7bVar;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        byte b = this.a;
        s7b s7bVar = this.b;
        switch (b) {
            case 0:
                s7bVar.A1();
                return;
            case 1:
                s7bVar.A1();
                return;
            default:
                s7bVar.a0.setAlpha(f);
                return;
        }
    }

    @Override
    public final void a0(float f, int i) {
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
