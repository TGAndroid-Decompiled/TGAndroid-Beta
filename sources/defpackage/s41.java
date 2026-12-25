package defpackage;
public final class s41 extends pt4 {
    public final byte a;

    public s41(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((y41) obj).inOutOffset;
            case 1:
                return ((rw6) obj).R;
            default:
                return ((rw6) obj).Q;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                y41.b((y41) obj, f);
                return;
            case 1:
                rw6 rw6Var = (rw6) obj;
                rw6Var.R = f;
                rw6Var.invalidate();
                return;
            default:
                rw6 rw6Var2 = (rw6) obj;
                rw6Var2.Q = f;
                rw6Var2.invalidate();
                return;
        }
    }
}
