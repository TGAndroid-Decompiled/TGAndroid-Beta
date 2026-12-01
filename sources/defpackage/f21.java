package defpackage;
public final class f21 extends um4 {
    public final byte a;

    public f21(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((l21) obj).inOutOffset;
            case 1:
                return ((om6) obj).O;
            default:
                return ((om6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                l21.b((l21) obj, f);
                return;
            case 1:
                om6 om6Var = (om6) obj;
                om6Var.O = f;
                om6Var.invalidate();
                return;
            default:
                om6 om6Var2 = (om6) obj;
                om6Var2.N = f;
                om6Var2.invalidate();
                return;
        }
    }
}
