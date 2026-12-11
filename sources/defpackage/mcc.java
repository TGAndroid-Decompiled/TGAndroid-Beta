package defpackage;
public final class mcc implements t46, s46 {
    public final hdc a;
    public final ca7 b;
    public final e31 c;
    public final yq2 d;

    public mcc(hdc hdcVar, ca7 ca7Var, e31 e31Var, yq2 yq2Var) {
        this.a = hdcVar;
        this.b = ca7Var;
        this.c = e31Var;
        this.d = yq2Var;
    }

    @Override
    public final void a(String str) {
        am.f3(new y4b(this.a, this.b, str, this.c, this.d, (byte) 9));
    }

    @Override
    public final void r(Exception exc) {
        am.f3(new p0b(this.a, this.b, this.c, this.d, (byte) 16));
    }
}
