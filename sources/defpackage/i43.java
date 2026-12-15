package defpackage;
public final class i43 extends qw4 implements ew4 {
    public final byte a;

    public i43(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((f53) this.receiver).getClass();
                return f53.a((String) obj, (String) obj2);
            case 1:
                ((f53) this.receiver).getClass();
                return f53.b((String) obj, (String) obj2);
            case 2:
                ((f53) this.receiver).getClass();
                return f53.a((String) obj, (String) obj2);
            case 3:
                ((f53) this.receiver).getClass();
                return f53.b((String) obj, (String) obj2);
            default:
                ((f53) this.receiver).getClass();
                return f53.b((String) obj, (String) obj2);
        }
    }
}
