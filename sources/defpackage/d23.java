package defpackage;
public final class d23 {
    public final byte a;
    public final String b;
    public final String c;

    public d23(String str, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                w1f.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
                this.b = str;
                this.c = (str2 == null || str2.length() <= 0) ? null : str2;
                return;
            default:
                this.b = str;
                this.c = str2;
                if (str.length() > 0) {
                    return;
                }
                ue6.j("userId should not be empty");
                throw null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 3:
                return this.b + ", " + this.c;
            default:
                return super.toString();
        }
    }

    public d23(String str, String str2, byte b, boolean z) {
        this.a = b;
        this.b = str;
        this.c = str2;
    }
}
