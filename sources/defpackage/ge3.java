package defpackage;
public final class ge3 implements hlb {
    public final byte a;
    public final Object b;

    public ge3(Object obj, byte b) {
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
                    return (q37) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    bqa.k(e);
                    return null;
                }
            case 1:
                return (de3) obj;
            case 2:
                return (lf3) obj;
            case 3:
                return (ne3) obj;
            default:
                return (xw9) obj;
        }
    }
}
