package defpackage;
public final class q75 {
    public String a;
    public String b;

    public q75(String str, String str2, byte b) {
        switch (b) {
            case 1:
                this.a = str;
                this.b = str2;
                return;
            default:
                dvh.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
                this.a = str;
                this.b = (str2 == null || str2.length() <= 0) ? null : str2;
                return;
        }
    }

    public final a99 a() {
        if (!"first_party".equals(this.b)) {
            if (this.a != null) {
                if (this.b != null) {
                    return new a99(this);
                }
                ji6.l("Product type must be provided.");
                return null;
            }
            ji6.l("Product id must be provided.");
            return null;
        }
        ji6.l("Serialized doc id must be provided for first party products.");
        return null;
    }
}
