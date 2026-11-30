package defpackage;
public final class u11 extends rl4 {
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
                return ((mk6) obj).O;
            default:
                return ((mk6) obj).N;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                a21.b((a21) obj, f);
                return;
            case 1:
                mk6 mk6Var = (mk6) obj;
                mk6Var.O = f;
                mk6Var.invalidate();
                return;
            default:
                mk6 mk6Var2 = (mk6) obj;
                mk6Var2.N = f;
                mk6Var2.invalidate();
                return;
        }
    }
}
