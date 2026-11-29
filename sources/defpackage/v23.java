package defpackage;
public final class v23 extends wt4 implements kt4 {
    public final byte a;

    public v23(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((s33) this.receiver).getClass();
                return s33.a((String) obj, (String) obj2);
            case 1:
                ((s33) this.receiver).getClass();
                return s33.b((String) obj, (String) obj2);
            case 2:
                ((s33) this.receiver).getClass();
                return s33.a((String) obj, (String) obj2);
            case 3:
                ((s33) this.receiver).getClass();
                return s33.b((String) obj, (String) obj2);
            default:
                ((s33) this.receiver).getClass();
                return s33.b((String) obj, (String) obj2);
        }
    }
}
