package defpackage;
public final class k33 extends wx4 implements kx4 {
    public final byte a;

    public k33(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((h43) this.receiver).getClass();
                return h43.a((String) obj, (String) obj2);
            case 1:
                ((h43) this.receiver).getClass();
                return h43.b((String) obj, (String) obj2);
            case 2:
                ((h43) this.receiver).getClass();
                return h43.a((String) obj, (String) obj2);
            case 3:
                ((h43) this.receiver).getClass();
                return h43.b((String) obj, (String) obj2);
            default:
                ((h43) this.receiver).getClass();
                return h43.b((String) obj, (String) obj2);
        }
    }
}
