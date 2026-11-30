package defpackage;
public final class d86 {
    public final a86 a;
    public final rfc b = new rfc(0.0f);
    public final rfc c = new rfc(0.0f);
    public final rfc d = new rfc(0.0f);
    public final rfc e = new rfc(0.0f);
    public final rfc f = new rfc(0.0f);
    public final rfc g = new rfc(0.0f);

    public d86(e86 e86Var, a86 a86Var) {
        this.a = a86Var;
    }

    public final void a(int i, boolean z) {
        float f = 0.0f;
        rfc rfcVar = this.c;
        rfc rfcVar2 = this.b;
        if (z) {
            rfcVar2.c = i;
            if (i > 0) {
                f = 1.0f;
            }
            rfcVar.c = f;
            return;
        }
        rfcVar2.d(i);
        if (i > 0) {
            f = 1.0f;
        }
        rfcVar.d(f);
    }
}
