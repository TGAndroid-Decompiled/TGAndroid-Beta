package defpackage;
public final class l9d implements qic {
    public final byte a;
    public final Object b;

    public l9d(Object obj, byte b) {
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
                n9d n9dVar = (n9d) obj2;
                if (((p16) obj) == p16.d && ((b = n9dVar.s) == 2 || b == 3)) {
                    n9dVar.s = (byte) 1;
                }
                n9dVar.h.run();
                return;
            default:
                Object[] objArr = (Object[]) obj;
                ((nh3) obj2).m0(true);
                return;
        }
    }
}
