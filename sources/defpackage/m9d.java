package defpackage;
public final class m9d implements qic {
    public final byte a;
    public final Object b;

    public m9d(Object obj, byte b) {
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
                o9d o9dVar = (o9d) obj2;
                if (((o16) obj) == o16.d && ((b = o9dVar.s) == 2 || b == 3)) {
                    o9dVar.s = (byte) 1;
                }
                o9dVar.h.run();
                return;
            default:
                Object[] objArr = (Object[]) obj;
                ((mh3) obj2).m0(true);
                return;
        }
    }
}
