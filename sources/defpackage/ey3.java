package defpackage;
public final class ey3 extends x3f {
    public final byte a;
    public final Object b;

    public ey3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((iy3) obj).j3 = false;
                return;
            case 1:
                ((xq7) obj).x1();
                return;
            case 2:
                ((a59) obj).w = false;
                return;
            default:
                ((y6a) obj).y1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((iy3) obj).j3 = true;
                return;
            case 3:
                ((y6a) obj).y1 = true;
                return;
            default:
                return;
        }
    }
}
