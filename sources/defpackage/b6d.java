package defpackage;
public final class b6d implements rfc {
    public final byte a;
    public final Object b;

    public b6d(Object obj, byte b) {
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
                d6d d6dVar = (d6d) obj2;
                if (((oz5) obj) == oz5.d && ((b = d6dVar.s) == 2 || b == 3)) {
                    d6dVar.s = (byte) 1;
                }
                d6dVar.h.run();
                return;
            default:
                Object[] objArr = (Object[]) obj;
                ((xg3) obj2).m0(true);
                return;
        }
    }
}
