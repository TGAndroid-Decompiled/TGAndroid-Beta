package defpackage;
public final class k5 {
    public String a;
    public String b;

    public k5(String str, String str2) {
        z6i.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.a = str;
        this.b = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    public final l59 a() {
        if (!"first_party".equals(this.b)) {
            if (this.a != null) {
                if (this.b != null) {
                    return new l59(this);
                }
                qf6.j("Product type must be provided.");
                return null;
            }
            qf6.j("Product id must be provided.");
            return null;
        }
        qf6.j("Serialized doc id must be provided for first party products.");
        return null;
    }

    public k5(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
    }
}
