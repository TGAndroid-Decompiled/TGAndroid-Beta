package defpackage;
public final class ky7 extends r7a {
    public final py7 d;

    public ky7(py7 py7Var) {
        this.d = py7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        py7 py7Var = this.d;
        anc ancVar = py7Var.v0;
        int i = py7Var.I;
        if (ancVar != null) {
            return (CharSequence) ancVar.a(Integer.valueOf(i));
        }
        return py7Var.d(i);
    }
}
