package defpackage;
public final class s21 extends on4 {
    public final byte a;

    public s21(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((y21) obj).inOutOffset;
            case 1:
                return ((in6) obj).O;
            default:
                return ((in6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                y21.b((y21) obj, f);
                return;
            case 1:
                in6 in6Var = (in6) obj;
                in6Var.O = f;
                in6Var.invalidate();
                return;
            default:
                in6 in6Var2 = (in6) obj;
                in6Var2.N = f;
                in6Var2.invalidate();
                return;
        }
    }
}
