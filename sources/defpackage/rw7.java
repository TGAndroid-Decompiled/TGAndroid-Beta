package defpackage;
public final class rw7 extends v5a {
    public final ww7 d;

    public rw7(ww7 ww7Var) {
        this.d = ww7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        ww7 ww7Var = this.d;
        nkc nkcVar = ww7Var.v0;
        int i = ww7Var.I;
        if (nkcVar != null) {
            return (CharSequence) nkcVar.a(Integer.valueOf(i));
        }
        return ww7Var.d(i);
    }
}
