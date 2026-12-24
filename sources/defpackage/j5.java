package defpackage;
public final class j5 {
    public final String a;
    public final String b;

    public j5(String str, String str2) {
        zkf.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.a = str;
        this.b = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    public j5(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
    }
}
