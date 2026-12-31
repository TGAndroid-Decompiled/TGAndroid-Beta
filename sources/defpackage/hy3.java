package defpackage;
public final class hy3 extends s7i {
    public final byte a;
    public final Object b;

    public hy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ky3) obj).m3 = false;
                return;
            case 1:
                ((w34) obj).j0 = false;
                return;
            case 2:
                ((rq7) obj).m2();
                return;
            case 3:
                ((r49) obj).w = false;
                return;
            default:
                ((q5a) obj).B1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ky3) obj).m3 = true;
                return;
            case 1:
                ((w34) obj).j0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((q5a) obj).B1 = true;
                return;
        }
    }
}
