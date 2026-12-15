package defpackage;
public final class kdc implements u56, t56 {
    public final String a;
    public final String b;
    public final vmc c;

    public kdc(vmc vmcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = vmcVar;
    }

    @Override
    public final void a(String str) {
        bec.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void k(Exception exc) {
        bec.y0(this.a, "en", this.b, this.c);
    }
}
