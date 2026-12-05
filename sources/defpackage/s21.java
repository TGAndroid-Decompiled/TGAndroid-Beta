package defpackage;
public final class s21 extends xn4 {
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
                return ((sn6) obj).O;
            default:
                return ((sn6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                y21.b((y21) obj, f);
                return;
            case 1:
                sn6 sn6Var = (sn6) obj;
                sn6Var.O = f;
                sn6Var.invalidate();
                return;
            default:
                sn6 sn6Var2 = (sn6) obj;
                sn6Var2.N = f;
                sn6Var2.invalidate();
                return;
        }
    }
}
