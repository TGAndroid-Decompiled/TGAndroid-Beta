package defpackage;
public final class lye implements b66, a66 {
    public final String a;
    public final String b;
    public final w7f c;

    public lye(w7f w7fVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = w7fVar;
    }

    @Override
    public final void a(String str) {
        yye.z0(this.a, str, this.b, this.c);
    }

    @Override
    public final void o(Exception exc) {
        yye.z0(this.a, "en", this.b, this.c);
    }
}
