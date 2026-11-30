package defpackage;
public final class tc3 implements jjb {
    public final byte a;
    public final Object b;

    public tc3(Object obj, byte b) {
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
                    return (z17) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    qja.k(e);
                    return null;
                }
            case 1:
                return (qc3) obj;
            case 2:
                return (xd3) obj;
            case 3:
                return (ad3) obj;
            default:
                return (gv9) obj;
        }
    }
}
