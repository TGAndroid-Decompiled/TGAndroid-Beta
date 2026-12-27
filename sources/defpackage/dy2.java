package defpackage;
public final class dy2 {
    public final byte a;
    public String b;

    public dy2(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }
}
