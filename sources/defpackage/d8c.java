package defpackage;
public final class d8c implements h26, g26 {
    public final String a;
    public final String b;
    public final lhc c;

    public d8c(lhc lhcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = lhcVar;
    }

    @Override
    public final void a(String str) {
        u8c.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void o(Exception exc) {
        u8c.y0(this.a, "en", this.b, this.c);
    }
}
