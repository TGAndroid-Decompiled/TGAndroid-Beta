package defpackage;
public final class r21 extends nn4 {
    public final byte a;

    public r21(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((x21) obj).inOutOffset;
            case 1:
                return ((hn6) obj).O;
            default:
                return ((hn6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                x21.b((x21) obj, f);
                return;
            case 1:
                hn6 hn6Var = (hn6) obj;
                hn6Var.O = f;
                hn6Var.invalidate();
                return;
            default:
                hn6 hn6Var2 = (hn6) obj;
                hn6Var2.N = f;
                hn6Var2.invalidate();
                return;
        }
    }
}
