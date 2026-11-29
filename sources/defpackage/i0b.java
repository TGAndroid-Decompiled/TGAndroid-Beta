package defpackage;
public final class i0b implements v94, nna {
    public final byte a;
    public final h2b b;

    public i0b(h2b h2bVar, byte b) {
        this.a = b;
        this.b = h2bVar;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        byte b = this.a;
        h2b h2bVar = this.b;
        switch (b) {
            case 0:
                h2bVar.s1();
                return;
            case 1:
                h2bVar.s1();
                return;
            default:
                h2bVar.X.setAlpha(f);
                return;
        }
    }

    @Override
    public final void X(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final int b() {
        return this.b.b0;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
