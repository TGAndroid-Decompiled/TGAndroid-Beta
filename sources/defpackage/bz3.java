package defpackage;
public final class bz3 extends s8f {
    public final byte a;
    public final Object b;

    public bz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fz3) obj).k3 = false;
                return;
            case 1:
                ((mt7) obj).f2();
                return;
            case 2:
                ((t89) obj).w = false;
                return;
            default:
                ((maa) obj).y1 = false;
                return;
        }
    }

    @Override
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fz3) obj).k3 = true;
                return;
            case 3:
                ((maa) obj).y1 = true;
                return;
            default:
                return;
        }
    }
}
