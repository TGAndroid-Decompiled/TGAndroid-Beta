package defpackage;
public final class me3 implements dnb {
    public final byte a;
    public final Object b;

    public me3(Object obj, byte b) {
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
                    return (i47) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    dma.k(e);
                    return null;
                }
            case 1:
                return (je3) obj;
            case 2:
                return (rf3) obj;
            case 3:
                return (te3) obj;
            default:
                return (ry9) obj;
        }
    }
}
