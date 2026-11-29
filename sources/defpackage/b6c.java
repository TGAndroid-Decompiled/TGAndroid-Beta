package defpackage;
public final class b6c implements b16, a16 {
    public final String a;
    public final String b;
    public final kfc c;

    public b6c(kfc kfcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = kfcVar;
    }

    @Override
    public final void a(String str) {
        s6c.E0(this.a, str, this.b, this.c);
    }

    @Override
    public final void n(Exception exc) {
        s6c.E0(this.a, "en", this.b, this.c);
    }
}
