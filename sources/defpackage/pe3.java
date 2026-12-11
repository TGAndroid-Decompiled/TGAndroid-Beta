package defpackage;
public final class pe3 implements vnb {
    public final byte a;
    public final Object b;

    public pe3(Object obj, byte b) {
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
                    return (a57) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    sma.l(e);
                    return null;
                }
            case 1:
                return (me3) obj;
            case 2:
                return (uf3) obj;
            case 3:
                return (we3) obj;
            default:
                return (dz9) obj;
        }
    }
}
