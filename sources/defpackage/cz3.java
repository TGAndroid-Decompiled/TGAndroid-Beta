package defpackage;
public final class cz3 extends ybf {
    public final byte a;
    public final Object b;

    public cz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fz3) obj).j3 = false;
                return;
            case 1:
                ((su7) obj).f2();
                return;
            case 2:
                ((qa9) obj).w = false;
                return;
            default:
                ((jca) obj).y1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fz3) obj).j3 = true;
                return;
            case 3:
                ((jca) obj).y1 = true;
                return;
            default:
                return;
        }
    }
}
