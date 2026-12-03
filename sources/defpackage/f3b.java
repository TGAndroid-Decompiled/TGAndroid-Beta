package defpackage;
public final class f3b implements sa4, iqa {
    public final byte a;
    public final e5b b;

    public f3b(e5b e5bVar, byte b) {
        this.a = b;
        this.b = e5bVar;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        byte b = this.a;
        e5b e5bVar = this.b;
        switch (b) {
            case 0:
                e5bVar.s1();
                return;
            case 1:
                e5bVar.s1();
                return;
            default:
                e5bVar.X.setAlpha(f);
                return;
        }
    }

    @Override
    public final void G(float f, int i) {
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
