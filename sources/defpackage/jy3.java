package defpackage;
public final class jy3 extends y5f {
    public final byte a;
    public final Object b;

    public jy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ny3) obj).k3 = false;
                return;
            case 1:
                ((rr7) obj).b2();
                return;
            case 2:
                ((s69) obj).w = false;
                return;
            default:
                ((r8a) obj).y1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ny3) obj).k3 = true;
                return;
            case 3:
                ((r8a) obj).y1 = true;
                return;
            default:
                return;
        }
    }
}
