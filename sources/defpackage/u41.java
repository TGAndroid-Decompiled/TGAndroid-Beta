package defpackage;
public final class u41 extends rt4 {
    public final byte a;

    public u41(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((a51) obj).inOutOffset;
            case 1:
                return ((uw6) obj).R;
            default:
                return ((uw6) obj).Q;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                a51.b((a51) obj, f);
                return;
            case 1:
                uw6 uw6Var = (uw6) obj;
                uw6Var.R = f;
                uw6Var.invalidate();
                return;
            default:
                uw6 uw6Var2 = (uw6) obj;
                uw6Var2.Q = f;
                uw6Var2.invalidate();
                return;
        }
    }
}
