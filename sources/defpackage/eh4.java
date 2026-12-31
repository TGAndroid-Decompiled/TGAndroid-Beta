package defpackage;
public final class eh4 implements yjf {
    public final byte a;
    public final yh4 b;

    public eh4(yh4 yh4Var, byte b) {
        this.a = b;
        this.b = yh4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yh4 yh4Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                yh4Var.finishFragment();
                return;
            case 1:
            case 3:
                yh4Var.z0((oxb) obj);
                return;
            case 2:
            default:
                yh4Var.y0((oxb) obj);
                return;
        }
    }
}
