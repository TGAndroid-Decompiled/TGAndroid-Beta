package defpackage;
public final class jy7 extends q7a {
    public final oy7 d;

    public jy7(oy7 oy7Var) {
        this.d = oy7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        oy7 oy7Var = this.d;
        ymc ymcVar = oy7Var.v0;
        int i = oy7Var.I;
        if (ymcVar != null) {
            return (CharSequence) ymcVar.a(Integer.valueOf(i));
        }
        return oy7Var.d(i);
    }
}
