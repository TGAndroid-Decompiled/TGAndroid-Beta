package defpackage;
public final class ju7 extends m3a {
    public final ou7 d;

    public ju7(ou7 ou7Var) {
        this.d = ou7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        ou7 ou7Var = this.d;
        thc thcVar = ou7Var.v0;
        int i = ou7Var.I;
        if (thcVar != null) {
            return (CharSequence) thcVar.a(Integer.valueOf(i));
        }
        return ou7Var.d(i);
    }
}
