package defpackage;
public final class m31 extends mp4 {
    public final byte a;

    public m31(byte b) {
        this.a = b;
    }

    @Override
    public final float a(Object obj) {
        switch (this.a) {
            case 0:
                return ((s31) obj).inOutOffset;
            case 1:
                return ((fq6) obj).R;
            default:
                return ((fq6) obj).Q;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        switch (this.a) {
            case 0:
                s31.b((s31) obj, f);
                return;
            case 1:
                fq6 fq6Var = (fq6) obj;
                fq6Var.R = f;
                fq6Var.invalidate();
                return;
            default:
                fq6 fq6Var2 = (fq6) obj;
                fq6Var2.Q = f;
                fq6Var2.invalidate();
                return;
        }
    }
}
