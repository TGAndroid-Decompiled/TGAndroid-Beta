package defpackage;
public final class re3 implements znb {
    public final byte a;
    public final Object b;

    public re3(Object obj, byte b) {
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
                    return (m57) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    zma.k(e);
                    return null;
                }
            case 1:
                return (oe3) obj;
            case 2:
                return (vf3) obj;
            case 3:
                return (ye3) obj;
            default:
                return (mz9) obj;
        }
    }
}
