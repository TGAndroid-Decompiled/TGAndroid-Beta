package defpackage;
public final class o41 extends kt4 {
    public final byte a;

    public o41(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((u41) obj).inOutOffset;
            case 1:
                return ((nw6) obj).R;
            default:
                return ((nw6) obj).Q;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                u41.b((u41) obj, f);
                return;
            case 1:
                nw6 nw6Var = (nw6) obj;
                nw6Var.R = f;
                nw6Var.invalidate();
                return;
            default:
                nw6 nw6Var2 = (nw6) obj;
                nw6Var2.Q = f;
                nw6Var2.invalidate();
                return;
        }
    }
}
