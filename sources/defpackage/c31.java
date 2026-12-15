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
                return ((dq6) obj).O;
            default:
                return ((dq6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                i31.b((i31) obj, f);
                return;
            case 1:
                dq6 dq6Var = (dq6) obj;
                dq6Var.O = f;
                dq6Var.invalidate();
                return;
            default:
                dq6 dq6Var2 = (dq6) obj;
                dq6Var2.N = f;
                dq6Var2.invalidate();
                return;
        }
    }
}
