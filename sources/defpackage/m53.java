package defpackage;
public final class m53 extends x05 implements l05 {
    public final byte a;

    public m53(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((j63) this.receiver).getClass();
                return j63.a((String) obj, (String) obj2);
            case 1:
                ((j63) this.receiver).getClass();
                return j63.b((String) obj, (String) obj2);
            case 2:
                ((j63) this.receiver).getClass();
                return j63.a((String) obj, (String) obj2);
            case 3:
                ((j63) this.receiver).getClass();
                return j63.b((String) obj, (String) obj2);
            default:
                ((j63) this.receiver).getClass();
                return j63.b((String) obj, (String) obj2);
        }
    }
}
