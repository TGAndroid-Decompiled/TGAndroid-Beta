package defpackage;
public final class v33 extends dw4 implements rv4 {
    public final byte a;

    public v33(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((r43) this.receiver).getClass();
                return r43.a((String) obj, (String) obj2);
            case 1:
                ((r43) this.receiver).getClass();
                return r43.b((String) obj, (String) obj2);
            case 2:
                ((r43) this.receiver).getClass();
                return r43.a((String) obj, (String) obj2);
            case 3:
                ((r43) this.receiver).getClass();
                return r43.b((String) obj, (String) obj2);
            default:
                ((r43) this.receiver).getClass();
                return r43.b((String) obj, (String) obj2);
        }
    }
}
