package defpackage;
public final class p1f implements d66, c66 {
    public final String a;
    public final String b;
    public final nbf c;

    public p1f(nbf nbfVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = nbfVar;
    }

    @Override
    public final void a(String str) {
        h2f.z0(this.a, str, this.b, this.c);
    }

    @Override
    public final void l(Exception exc) {
        h2f.z0(this.a, "en", this.b, this.c);
    }
}
