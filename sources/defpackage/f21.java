package defpackage;
public final class f21 extends tm4 {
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
                return ((nm6) obj).O;
            default:
                return ((nm6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                l21.b((l21) obj, f);
                return;
            case 1:
                nm6 nm6Var = (nm6) obj;
                nm6Var.O = f;
                nm6Var.invalidate();
                return;
            default:
                nm6 nm6Var2 = (nm6) obj;
                nm6Var2.N = f;
                nm6Var2.invalidate();
                return;
        }
    }
}
