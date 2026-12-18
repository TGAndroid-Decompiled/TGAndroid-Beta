package defpackage;
public final class n48 extends kfa {
    public final s48 d;

    public n48(s48 s48Var) {
        this.d = s48Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        s48 s48Var = this.d;
        zvc zvcVar = s48Var.y0;
        int i = s48Var.L;
        if (zvcVar != null) {
            return (CharSequence) zvcVar.a(Integer.valueOf(i));
        }
        return s48Var.d(i);
    }
}
