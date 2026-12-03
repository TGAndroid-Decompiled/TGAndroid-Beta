package defpackage;
public final class he3 implements ilb {
    public final byte a;
    public final Object b;

    public he3(Object obj, byte b) {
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
                    return (s37) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    cqa.k(e);
                    return null;
                }
            case 1:
                return (ee3) obj;
            case 2:
                return (mf3) obj;
            case 3:
                return (oe3) obj;
            default:
                return (yw9) obj;
        }
    }
}
