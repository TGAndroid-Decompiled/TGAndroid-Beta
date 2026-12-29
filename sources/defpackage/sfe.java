package defpackage;
public final class sfe implements bua, lc4 {
    public final byte a;
    public final wfe b;

    public sfe(wfe wfeVar, byte b) {
        this.a = b;
        this.b = wfeVar;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        byte b = this.a;
        wfe wfeVar = this.b;
        switch (b) {
            case 1:
                wfeVar.P0();
                return;
            case 2:
                wfeVar.P0();
                return;
            default:
                wfeVar.a0.setAlpha(f);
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
