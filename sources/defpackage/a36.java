package defpackage;
public final class a36 {
    public final byte a;
    public String b;

    public a36(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }
}
