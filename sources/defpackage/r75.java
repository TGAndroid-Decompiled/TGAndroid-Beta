package defpackage;
public final class r75 {
    public String a;
    public String b;

    public r75(String str, String str2, byte b) {
        switch (b) {
            case 1:
                this.a = str;
                this.b = str2;
                return;
            default:
                ryh.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
                this.a = str;
                this.b = (str2 == null || str2.length() <= 0) ? null : str2;
                return;
        }
    }

    public final ta9 a() {
        if (!"first_party".equals(this.b)) {
            if (this.a != null) {
                if (this.b != null) {
                    return new ta9(this);
                }
                ej6.j("Product type must be provided.");
                return null;
            }
            ej6.j("Product id must be provided.");
            return null;
        }
        ej6.j("Serialized doc id must be provided for first party products.");
        return null;
    }
}
