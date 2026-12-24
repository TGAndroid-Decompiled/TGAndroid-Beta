package defpackage;
public final class eoc implements hc6, gc6 {
    public final String a;
    public final String b;
    public final dyc c;

    public eoc(dyc dycVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = dycVar;
    }

    @Override
    public final void a(String str) {
        voc.z0(this.a, str, this.b, this.c);
    }

    @Override
    public final void j(Exception exc) {
        voc.z0(this.a, "en", this.b, this.c);
    }
}
