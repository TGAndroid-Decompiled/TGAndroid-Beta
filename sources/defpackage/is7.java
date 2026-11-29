package defpackage;
public final class is7 extends l1a {
    public final ns7 d;

    public is7(ns7 ns7Var) {
        this.d = ns7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        ns7 ns7Var = this.d;
        sfc sfcVar = ns7Var.v0;
        int i = ns7Var.I;
        if (sfcVar != null) {
            return (CharSequence) sfcVar.a(Integer.valueOf(i));
        }
        return ns7Var.d(i);
    }
}
