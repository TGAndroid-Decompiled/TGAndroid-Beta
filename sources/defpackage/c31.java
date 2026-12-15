package defpackage;
public final class c31 extends to4 {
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
                return ((bq6) obj).O;
            default:
                return ((bq6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                i31.b((i31) obj, f);
                return;
            case 1:
                bq6 bq6Var = (bq6) obj;
                bq6Var.O = f;
                bq6Var.invalidate();
                return;
            default:
                bq6 bq6Var2 = (bq6) obj;
                bq6Var2.N = f;
                bq6Var2.invalidate();
                return;
        }
    }
}
