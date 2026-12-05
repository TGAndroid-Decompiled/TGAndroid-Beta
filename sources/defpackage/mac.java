package defpackage;
public final class mac implements l36, k36 {
    public final String a;
    public final String b;
    public final yjc c;

    public mac(yjc yjcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = yjcVar;
    }

    @Override
    public final void a(String str) {
        dbc.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void l(Exception exc) {
        dbc.y0(this.a, "en", this.b, this.c);
    }
}
