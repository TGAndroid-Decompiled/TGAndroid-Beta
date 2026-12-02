package defpackage;
public final class iu5 {
    public final byte a = 0;
    public String b;

    public iu5(String str) {
        this.b = str;
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                return "<" + this.b + '>';
            default:
                return super.toString();
        }
    }

    public iu5() {
    }
}
