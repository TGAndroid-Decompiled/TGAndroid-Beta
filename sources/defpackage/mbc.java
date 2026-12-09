package defpackage;
public final class mbc implements w46, v46 {
    public final String a;
    public final String b;
    public final zkc c;

    public mbc(zkc zkcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = zkcVar;
    }

    @Override
    public final void a(String str) {
        dcc.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void l(Exception exc) {
        dcc.y0(this.a, "en", this.b, this.c);
    }
}
