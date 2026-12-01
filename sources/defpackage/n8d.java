package defpackage;
public final class n8d implements vhc {
    public final byte a;
    public final Object b;

    public n8d(Object obj, byte b) {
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
                p8d p8dVar = (p8d) obj2;
                if (((t06) obj) == t06.d && ((b = p8dVar.s) == 2 || b == 3)) {
                    p8dVar.s = (byte) 1;
                }
                p8dVar.h.run();
                return;
            default:
                Object[] objArr = (Object[]) obj;
                ((tg3) obj2).l0(true);
                return;
        }
    }
}
