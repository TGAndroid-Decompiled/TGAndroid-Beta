package defpackage;
public final class kw7 extends l5a {
    public final pw7 d;

    public kw7(pw7 pw7Var) {
        this.d = pw7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        pw7 pw7Var = this.d;
        gkc gkcVar = pw7Var.v0;
        int i = pw7Var.I;
        if (gkcVar != null) {
            return (CharSequence) gkcVar.a(Integer.valueOf(i));
        }
        return pw7Var.d(i);
    }
}
