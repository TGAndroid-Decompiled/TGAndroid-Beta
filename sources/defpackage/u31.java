package defpackage;
public final class u31 extends ls4 {
    public final byte a;

    public u31(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((a41) obj).inOutOffset;
            case 1:
                return ((kv6) obj).R;
            default:
                return ((kv6) obj).Q;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                a41.b((a41) obj, f);
                return;
            case 1:
                kv6 kv6Var = (kv6) obj;
                kv6Var.R = f;
                kv6Var.invalidate();
                return;
            default:
                kv6 kv6Var2 = (kv6) obj;
                kv6Var2.Q = f;
                kv6Var2.invalidate();
                return;
        }
    }
}
