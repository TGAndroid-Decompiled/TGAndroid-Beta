package defpackage;
public final class lnb implements jqa, ta4 {
    public final byte a;
    public final pnb b;

    public lnb(pnb pnbVar, byte b) {
        this.a = b;
        this.b = pnbVar;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        byte b = this.a;
        pnb pnbVar = this.b;
        switch (b) {
            case 1:
                pnbVar.H0();
                return;
            case 2:
                pnbVar.H0();
                return;
            default:
                pnbVar.X.setAlpha(f);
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
