package defpackage;
public final class c31 extends so4 {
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
                return ((aq6) obj).O;
            default:
                return ((aq6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                i31.b((i31) obj, f);
                return;
            case 1:
                aq6 aq6Var = (aq6) obj;
                aq6Var.O = f;
                aq6Var.invalidate();
                return;
            default:
                aq6 aq6Var2 = (aq6) obj;
                aq6Var2.N = f;
                aq6Var2.invalidate();
                return;
        }
    }
}
