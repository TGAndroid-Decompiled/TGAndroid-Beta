package defpackage;
public final class id3 implements nib {
    public final byte a;
    public final Object b;

    public id3(Object obj, byte b) {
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
                    return (j37) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    qba.p(e);
                    return null;
                }
            case 1:
                return (fd3) obj;
            case 2:
                return (kd3) obj;
            case 3:
                return (qe3) obj;
            case 4:
                return (qd3) obj;
            default:
                return (ff9) obj;
        }
    }
}
