package defpackage;
public final class ku7 extends n3a {
    public final pu7 d;

    public ku7(pu7 pu7Var) {
        this.d = pu7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        pu7 pu7Var = this.d;
        whc whcVar = pu7Var.v0;
        int i = pu7Var.I;
        if (whcVar != null) {
            return (CharSequence) whcVar.a(Integer.valueOf(i));
        }
        return pu7Var.d(i);
    }
}
