package defpackage;
public final class r21 extends mn4 {
    public final byte a;

    public r21(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((x21) obj).inOutOffset;
            case 1:
                return ((gn6) obj).O;
            default:
                return ((gn6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                x21.b((x21) obj, f);
                return;
            case 1:
                gn6 gn6Var = (gn6) obj;
                gn6Var.O = f;
                gn6Var.invalidate();
                return;
            default:
                gn6 gn6Var2 = (gn6) obj;
                gn6Var2.N = f;
                gn6Var2.invalidate();
                return;
        }
    }
}
