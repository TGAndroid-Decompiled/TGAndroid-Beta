package defpackage;
public final class c31 extends qo4 {
    public final byte a;

    public c31(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((i31) obj).inOutOffset;
            case 1:
                return ((yp6) obj).O;
            default:
                return ((yp6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                i31.b((i31) obj, f);
                return;
            case 1:
                yp6 yp6Var = (yp6) obj;
                yp6Var.O = f;
                yp6Var.invalidate();
                return;
            default:
                yp6 yp6Var2 = (yp6) obj;
                yp6Var2.N = f;
                yp6Var2.invalidate();
                return;
        }
    }
}
