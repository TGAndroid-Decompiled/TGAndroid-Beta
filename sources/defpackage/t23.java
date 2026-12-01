package defpackage;
public final class t23 extends tu4 implements hu4 {
    public final byte a;

    public t23(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((q33) this.receiver).getClass();
                return q33.a((String) obj, (String) obj2);
            case 1:
                ((q33) this.receiver).getClass();
                return q33.b((String) obj, (String) obj2);
            case 2:
                ((q33) this.receiver).getClass();
                return q33.a((String) obj, (String) obj2);
            case 3:
                ((q33) this.receiver).getClass();
                return q33.b((String) obj, (String) obj2);
            default:
                ((q33) this.receiver).getClass();
                return q33.b((String) obj, (String) obj2);
        }
    }
}
