package defpackage;
public final class c34 extends tkf {
    public final byte a;
    public final Object b;

    public c34(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((f34) obj).m3 = false;
                return;
            case 1:
                ((o08) obj).m2();
                return;
            case 2:
                ((lg9) obj).w = false;
                return;
            default:
                ((xia) obj).B1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((f34) obj).m3 = true;
                return;
            case 3:
                ((xia) obj).B1 = true;
                return;
            default:
                return;
        }
    }
}
