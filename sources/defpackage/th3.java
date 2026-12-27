package defpackage;
public final class th3 implements ozb {
    public final byte a;
    public final Object b;

    public th3(Object obj, byte b) {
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
                    return (wc7) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    oga.r(e);
                    return null;
                }
            case 1:
                return (qh3) obj;
            case 2:
                return (vh3) obj;
            case 3:
                return (bj3) obj;
            case 4:
                return (bi3) obj;
            default:
                return (cs9) obj;
        }
    }
}
