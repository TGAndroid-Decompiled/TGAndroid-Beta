package defpackage;
public final class i7d implements ngc {
    public final byte a;
    public final Object b;

    public i7d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                k7d k7dVar = (k7d) obj2;
                if (((wz5) obj) == wz5.d && ((b = k7dVar.s) == 2 || b == 3)) {
                    k7dVar.s = (byte) 1;
                }
                k7dVar.h.run();
                return;
            default:
                Object[] objArr = (Object[]) obj;
                ((ag3) obj2).m0(true);
                return;
        }
    }
}
