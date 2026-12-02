package defpackage;
public final class m33 extends mv4 implements av4 {
    public final byte a;

    public m33(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((j43) this.receiver).getClass();
                return j43.a((String) obj, (String) obj2);
            case 1:
                ((j43) this.receiver).getClass();
                return j43.b((String) obj, (String) obj2);
            case 2:
                ((j43) this.receiver).getClass();
                return j43.a((String) obj, (String) obj2);
            case 3:
                ((j43) this.receiver).getClass();
                return j43.b((String) obj, (String) obj2);
            default:
                ((j43) this.receiver).getClass();
                return j43.b((String) obj, (String) obj2);
        }
    }
}
