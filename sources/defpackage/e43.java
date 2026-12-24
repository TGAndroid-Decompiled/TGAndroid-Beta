package defpackage;
public final class e43 extends ax4 implements ow4 {
    public final byte a;

    public e43(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((b53) this.receiver).getClass();
                return b53.a((String) obj, (String) obj2);
            case 1:
                ((b53) this.receiver).getClass();
                return b53.b((String) obj, (String) obj2);
            case 2:
                ((b53) this.receiver).getClass();
                return b53.a((String) obj, (String) obj2);
            case 3:
                ((b53) this.receiver).getClass();
                return b53.b((String) obj, (String) obj2);
            default:
                ((b53) this.receiver).getClass();
                return b53.b((String) obj, (String) obj2);
        }
    }
}
