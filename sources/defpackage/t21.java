package defpackage;
public final class t21 extends zl4 {
    public final byte a;

    public t21(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((z21) obj).inOutOffset;
            case 1:
                return ((hl6) obj).O;
            default:
                return ((hl6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                z21.b((z21) obj, f);
                return;
            case 1:
                hl6 hl6Var = (hl6) obj;
                hl6Var.O = f;
                hl6Var.invalidate();
                return;
            default:
                hl6 hl6Var2 = (hl6) obj;
                hl6Var2.N = f;
                hl6Var2.invalidate();
                return;
        }
    }
}
