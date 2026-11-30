package defpackage;
public final class u11 extends wl4 {
    public final byte a;

    public u11(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((a21) obj).inOutOffset;
            case 1:
                return ((ql6) obj).O;
            default:
                return ((ql6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                a21.b((a21) obj, f);
                return;
            case 1:
                ql6 ql6Var = (ql6) obj;
                ql6Var.O = f;
                ql6Var.invalidate();
                return;
            default:
                ql6 ql6Var2 = (ql6) obj;
                ql6Var2.N = f;
                ql6Var2.invalidate();
                return;
        }
    }
}
