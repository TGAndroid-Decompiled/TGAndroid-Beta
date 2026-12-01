package defpackage;
public final class jx3 extends a3f {
    public final byte a;
    public final Object b;

    public jx3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((nx3) obj).j3 = false;
                return;
            case 1:
                ((hq7) obj).v1();
                return;
            case 2:
                ((j49) obj).w = false;
                return;
            default:
                ((i6a) obj).y1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((nx3) obj).j3 = true;
                return;
            case 3:
                ((i6a) obj).y1 = true;
                return;
            default:
                return;
        }
    }
}
