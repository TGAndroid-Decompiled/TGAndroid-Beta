package defpackage;
public final class r5c implements g06, f06 {
    public final String a;
    public final String b;
    public final zec c;

    public r5c(zec zecVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = zecVar;
    }

    @Override
    public final void a(String str) {
        i6c.E0(this.a, str, this.b, this.c);
    }

    @Override
    public final void l(Exception exc) {
        i6c.E0(this.a, "en", this.b, this.c);
    }
}
