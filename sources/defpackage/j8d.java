package defpackage;
public final class j8d implements phc {
    public final byte a;
    public final Object b;

    public j8d(Object obj, byte b) {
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
                l8d l8dVar = (l8d) obj2;
                if (((t06) obj) == t06.d && ((b = l8dVar.s) == 2 || b == 3)) {
                    l8dVar.s = (byte) 1;
                }
                l8dVar.h.run();
                return;
            default:
                Object[] objArr = (Object[]) obj;
                ((tg3) obj2).l0(true);
                return;
        }
    }
}
