package defpackage;
public final class my7 extends t7a {
    public final ry7 d;

    public my7(ry7 ry7Var) {
        this.d = ry7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        ry7 ry7Var = this.d;
        dnc dncVar = ry7Var.v0;
        int i = ry7Var.I;
        if (dncVar != null) {
            return (CharSequence) dncVar.a(Integer.valueOf(i));
        }
        return ry7Var.d(i);
    }
}
