package defpackage;
public final class e9b implements nb4, xva {
    public final byte a;
    public final fbb b;

    public e9b(fbb fbbVar, byte b) {
        this.a = b;
        this.b = fbbVar;
    }

    @Override
    public final int b() {
        return this.b.b0;
    }

    @Override
    public final void o0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        byte b = this.a;
        fbb fbbVar = this.b;
        switch (b) {
            case 0:
                fbbVar.t1();
                return;
            case 1:
                fbbVar.t1();
                return;
            default:
                fbbVar.X.setAlpha(f);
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
