package defpackage;
public final class s33 {
    public String a;
    public String b;

    public s33(String str, String str2, byte b) {
        switch (b) {
            case 1:
                z6f.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
                this.a = str;
                this.b = (str2 == null || str2.length() <= 0) ? null : str2;
                return;
            case 2:
                this.a = str;
                this.b = str2;
                return;
            default:
                this.a = str;
                this.b = str2;
                if (str.length() > 0) {
                    return;
                }
                ei6.j("userId should not be empty");
                throw null;
        }
    }

    public final k99 a() {
        if (!"first_party".equals(this.b)) {
            if (this.a != null) {
                if (this.b != null) {
                    return new k99(this);
                }
                ei6.j("Product type must be provided.");
                return null;
            }
            ei6.j("Product id must be provided.");
            return null;
        }
        ei6.j("Serialized doc id must be provided for first party products.");
        return null;
    }
}
