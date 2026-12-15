package defpackage;
public final class gdc implements r56, q56 {
    public final String a;
    public final String b;
    public final qmc c;

    public gdc(qmc qmcVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = qmcVar;
    }

    @Override
    public final void a(String str) {
        xdc.y0(this.a, str, this.b, this.c);
    }

    @Override
    public final void k(Exception exc) {
        xdc.y0(this.a, "en", this.b, this.c);
    }
}
