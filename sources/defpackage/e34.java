package defpackage;
public final class e34 extends bmf {
    public final byte a;
    public final Object b;

    public e34(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((h34) obj).m3 = false;
                return;
            case 1:
                ((c18) obj).m2();
                return;
            case 2:
                ((kh9) obj).w = false;
                return;
            default:
                ((xja) obj).B1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((h34) obj).m3 = true;
                return;
            case 3:
                ((xja) obj).B1 = true;
                return;
            default:
                return;
        }
    }
}
