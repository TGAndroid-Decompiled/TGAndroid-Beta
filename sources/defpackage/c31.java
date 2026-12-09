package defpackage;
public final class c31 extends do4 {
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
                return ((fp6) obj).O;
            default:
                return ((fp6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                i31.b((i31) obj, f);
                return;
            case 1:
                fp6 fp6Var = (fp6) obj;
                fp6Var.O = f;
                fp6Var.invalidate();
                return;
            default:
                fp6 fp6Var2 = (fp6) obj;
                fp6Var2.N = f;
                fp6Var2.invalidate();
                return;
        }
    }
}
