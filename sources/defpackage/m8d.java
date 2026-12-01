package defpackage;
public final class m8d implements shc {
    public final byte a;
    public final Object b;

    public m8d(Object obj, byte b) {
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
                o8d o8dVar = (o8d) obj2;
                if (((u06) obj) == u06.d && ((b = o8dVar.s) == 2 || b == 3)) {
                    o8dVar.s = (byte) 1;
                }
                o8dVar.h.run();
                return;
            default:
                Object[] objArr = (Object[]) obj;
                ((tg3) obj2).l0(true);
                return;
        }
    }
}
