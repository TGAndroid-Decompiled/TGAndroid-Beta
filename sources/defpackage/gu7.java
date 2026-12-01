package defpackage;
public final class gu7 extends j3a {
    public final lu7 d;

    public gu7(lu7 lu7Var) {
        this.d = lu7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        lu7 lu7Var = this.d;
        qhc qhcVar = lu7Var.v0;
        int i = lu7Var.I;
        if (qhcVar != null) {
            return (CharSequence) qhcVar.a(Integer.valueOf(i));
        }
        return lu7Var.d(i);
    }
}
