package defpackage;
public final class av7 extends d4a {
    public final fv7 d;

    public av7(fv7 fv7Var) {
        this.d = fv7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        fv7 fv7Var = this.d;
        ric ricVar = fv7Var.v0;
        int i = fv7Var.I;
        if (ricVar != null) {
            return (CharSequence) ricVar.a(Integer.valueOf(i));
        }
        return fv7Var.d(i);
    }
}
