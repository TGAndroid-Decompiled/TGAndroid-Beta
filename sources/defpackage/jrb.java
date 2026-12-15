package defpackage;
public final class jrb implements aua, nb4 {
    public final byte a;
    public final nrb b;

    public jrb(nrb nrbVar, byte b) {
        this.a = b;
        this.b = nrbVar;
    }

    @Override
    public final void F(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final int b() {
        return this.b.b0;
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        byte b = this.a;
        nrb nrbVar = this.b;
        switch (b) {
            case 1:
                nrbVar.I0();
                return;
            case 2:
                nrbVar.I0();
                return;
            default:
                nrbVar.X.setAlpha(f);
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
