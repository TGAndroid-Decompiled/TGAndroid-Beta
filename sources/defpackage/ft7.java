package defpackage;
public final class ft7 extends k2a {
    public final kt7 d;

    public ft7(kt7 kt7Var) {
        this.d = kt7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        kt7 kt7Var = this.d;
        ogc ogcVar = kt7Var.v0;
        int i = kt7Var.I;
        if (ogcVar != null) {
            return (CharSequence) ogcVar.a(Integer.valueOf(i));
        }
        return kt7Var.d(i);
    }
}
