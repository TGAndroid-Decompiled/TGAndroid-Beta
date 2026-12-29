package defpackage;
public final class n31 extends np4 {
    public final byte a;

    public n31(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((t31) obj).inOutOffset;
            case 1:
                return ((ar6) obj).R;
            default:
                return ((ar6) obj).Q;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                t31.b((t31) obj, f);
                return;
            case 1:
                ar6 ar6Var = (ar6) obj;
                ar6Var.R = f;
                ar6Var.invalidate();
                return;
            default:
                ar6 ar6Var2 = (ar6) obj;
                ar6Var2.Q = f;
                ar6Var2.invalidate();
                return;
        }
    }
}
