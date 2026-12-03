package defpackage;
public final class n33 extends nv4 implements bv4 {
    public final byte a;

    public n33(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((k43) this.receiver).getClass();
                return k43.a((String) obj, (String) obj2);
            case 1:
                ((k43) this.receiver).getClass();
                return k43.b((String) obj, (String) obj2);
            case 2:
                ((k43) this.receiver).getClass();
                return k43.a((String) obj, (String) obj2);
            case 3:
                ((k43) this.receiver).getClass();
                return k43.b((String) obj, (String) obj2);
            default:
                ((k43) this.receiver).getClass();
                return k43.b((String) obj, (String) obj2);
        }
    }
}
