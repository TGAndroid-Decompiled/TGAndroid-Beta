package defpackage;
public final class c31 extends co4 {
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
                return ((ep6) obj).O;
            default:
                return ((ep6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                i31.b((i31) obj, f);
                return;
            case 1:
                ep6 ep6Var = (ep6) obj;
                ep6Var.O = f;
                ep6Var.invalidate();
                return;
            default:
                ep6 ep6Var2 = (ep6) obj;
                ep6Var2.N = f;
                ep6Var2.invalidate();
                return;
        }
    }
}
