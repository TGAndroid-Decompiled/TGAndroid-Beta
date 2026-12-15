package defpackage;
public final class df3 implements rpb {
    public final byte a;
    public final Object b;

    public df3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (z57) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    kja.l(e);
                    return null;
                }
            case 1:
                return (af3) obj;
            case 2:
                return (hg3) obj;
            case 3:
                return (kf3) obj;
            default:
                return (m0a) obj;
        }
    }
}
