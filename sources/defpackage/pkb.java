package defpackage;
public final class pkb implements nna, v94 {
    public final byte a;
    public final tkb b;

    public pkb(tkb tkbVar, byte b) {
        this.a = b;
        this.b = tkbVar;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        byte b = this.a;
        tkb tkbVar = this.b;
        switch (b) {
            case 1:
                tkbVar.H0();
                return;
            case 2:
                tkbVar.H0();
                return;
            default:
                tkbVar.X.setAlpha(f);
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
