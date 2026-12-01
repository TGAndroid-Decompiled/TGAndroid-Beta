package defpackage;
public final class f8c implements g26, f26 {
    public final String a;
    public final String b;
    public final ohc c;

    public f8c(ohc ohcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = ohcVar;
    }

    @Override
    public final void a(String str) {
        w8c.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void l(Exception exc) {
        w8c.y0(this.a, "en", this.b, this.c);
    }
}
