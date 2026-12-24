package defpackage;
public final class bi3 implements vzb {
    public final byte a;
    public final Object b;

    public bi3(Object obj, byte b) {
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
                    return (ed7) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    vga.q(e);
                    return null;
                }
            case 1:
                return (yh3) obj;
            case 2:
                return (di3) obj;
            case 3:
                return (kj3) obj;
            case 4:
                return (ki3) obj;
            default:
                return (is9) obj;
        }
    }
}
