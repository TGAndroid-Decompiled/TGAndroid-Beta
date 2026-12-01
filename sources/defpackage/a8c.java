package defpackage;
public final class a8c implements g26, f26 {
    public final String a;
    public final String b;
    public final ihc c;

    public a8c(ihc ihcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = ihcVar;
    }

    @Override
    public final void a(String str) {
        r8c.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void o(Exception exc) {
        r8c.y0(this.a, "en", this.b, this.c);
    }
}
