package defpackage;
public final class r33 extends aw4 implements ov4 {
    public final byte a;

    public r33(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((n43) this.receiver).getClass();
                return n43.a((String) obj, (String) obj2);
            case 1:
                ((n43) this.receiver).getClass();
                return n43.b((String) obj, (String) obj2);
            case 2:
                ((n43) this.receiver).getClass();
                return n43.a((String) obj, (String) obj2);
            case 3:
                ((n43) this.receiver).getClass();
                return n43.b((String) obj, (String) obj2);
            default:
                ((n43) this.receiver).getClass();
                return n43.b((String) obj, (String) obj2);
        }
    }
}
