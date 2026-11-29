package defpackage;
public final class pd3 implements mib {
    public final byte a;
    public final Object b;

    public pd3(Object obj, byte b) {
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
                    return (r17) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    ou9.i(e);
                    return null;
                }
            case 1:
                return (md3) obj;
            case 2:
                return (ue3) obj;
            case 3:
                return (wd3) obj;
            default:
                return (hu9) obj;
        }
    }
}
