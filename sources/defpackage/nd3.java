package defpackage;
public final class nd3 implements lkb {
    public final byte a;
    public final Object b;

    public nd3(Object obj, byte b) {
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
                    return (x27) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    ska.k(e);
                    return null;
                }
            case 1:
                return (kd3) obj;
            case 2:
                return (se3) obj;
            case 3:
                return (ud3) obj;
            default:
                return (fw9) obj;
        }
    }
}
