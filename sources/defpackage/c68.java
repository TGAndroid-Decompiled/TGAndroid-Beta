package defpackage;
public final class c68 extends bha {
    public final h68 d;

    public c68(h68 h68Var) {
        this.d = h68Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        h68 h68Var = this.d;
        lyc lycVar = h68Var.y0;
        int i = h68Var.L;
        if (lycVar != null) {
            return (CharSequence) lycVar.a(Integer.valueOf(i));
        }
        return h68Var.d(i);
    }
}
