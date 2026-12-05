package defpackage;
public final class fy3 extends u5f {
    public final byte a;
    public final Object b;

    public fy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jy3) obj).j3 = false;
                return;
            case 1:
                ((lr7) obj).Z1();
                return;
            case 2:
                ((j69) obj).w = false;
                return;
            default:
                ((g8a) obj).y1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jy3) obj).j3 = true;
                return;
            case 3:
                ((g8a) obj).y1 = true;
                return;
            default:
                return;
        }
    }
}
