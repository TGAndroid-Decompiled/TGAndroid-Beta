package defpackage;
public final class eld implements g3b, ag4 {
    public final byte a;
    public final ild b;

    public eld(ild ildVar, byte b) {
        this.a = b;
        this.b = ildVar;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        byte b = this.a;
        ild ildVar = this.b;
        switch (b) {
            case 1:
                ildVar.P0();
                return;
            case 2:
                ildVar.P0();
                return;
            default:
                ildVar.a0.setAlpha(f);
                return;
        }
    }

    @Override
    public final int b() {
        return this.b.e0;
    }

    @Override
    public final void e0(float f, int i) {
        byte b = this.a;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
