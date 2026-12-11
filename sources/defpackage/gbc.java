package defpackage;
public final class gbc implements t46, s46 {
    public final String a;
    public final String b;
    public final qkc c;

    public gbc(qkc qkcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = qkcVar;
    }

    @Override
    public final void a(String str) {
        xbc.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void r(Exception exc) {
        xbc.y0(this.a, "en", this.b, this.c);
    }
}
