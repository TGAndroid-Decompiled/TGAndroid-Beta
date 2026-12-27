package defpackage;
public final class h63 extends w15 implements k15 {
    public final byte a;

    public h63(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((e73) this.receiver).getClass();
                return e73.a((String) obj, (String) obj2);
            case 1:
                ((e73) this.receiver).getClass();
                return e73.b((String) obj, (String) obj2);
            case 2:
                ((e73) this.receiver).getClass();
                return e73.a((String) obj, (String) obj2);
            case 3:
                ((e73) this.receiver).getClass();
                return e73.b((String) obj, (String) obj2);
            default:
                ((e73) this.receiver).getClass();
                return e73.b((String) obj, (String) obj2);
        }
    }
}
