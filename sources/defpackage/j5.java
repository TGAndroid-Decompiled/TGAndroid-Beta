package defpackage;
public final class j5 {
    public String a;
    public String b;

    public j5(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
    }

    public final lb9 a() {
        if (!"first_party".equals(this.b)) {
            if (this.a != null) {
                if (this.b != null) {
                    return new lb9(this);
                }
                vi6.i("Product type must be provided.");
                return null;
            }
            vi6.i("Product id must be provided.");
            return null;
        }
        vi6.i("Serialized doc id must be provided for first party products.");
        return null;
    }
}
