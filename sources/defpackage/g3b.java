package defpackage;
public final class g3b implements ta4, jqa {
    public final byte a;
    public final f5b b;

    public g3b(f5b f5bVar, byte b) {
        this.a = b;
        this.b = f5bVar;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        byte b = this.a;
        f5b f5bVar = this.b;
        switch (b) {
            case 0:
                f5bVar.s1();
                return;
            case 1:
                f5bVar.s1();
                return;
            default:
                f5bVar.X.setAlpha(f);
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
