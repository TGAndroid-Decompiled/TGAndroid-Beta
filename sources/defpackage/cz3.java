package defpackage;
public final class cz3 extends w8f {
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
                ((gz3) obj).k3 = false;
                return;
            case 1:
                ((pt7) obj).f2();
                return;
            case 2:
                ((w89) obj).w = false;
                return;
            default:
                ((paa) obj).y1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gz3) obj).k3 = true;
                return;
            case 3:
                ((paa) obj).y1 = true;
                return;
            default:
                return;
        }
    }
}
