package defpackage;
public final class b31 extends bn4 {
    public final byte a;

    public b31(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((h31) obj).inOutOffset;
            case 1:
                return ((jn6) obj).R;
            default:
                return ((jn6) obj).Q;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                h31.b((h31) obj, f);
                return;
            case 1:
                jn6 jn6Var = (jn6) obj;
                jn6Var.R = f;
                jn6Var.invalidate();
                return;
            default:
                jn6 jn6Var2 = (jn6) obj;
                jn6Var2.Q = f;
                jn6Var2.invalidate();
                return;
        }
    }
}
