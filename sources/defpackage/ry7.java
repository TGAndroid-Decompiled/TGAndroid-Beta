package defpackage;
public final class ry7 extends y6a {
    public final wy7 d;

    public ry7(wy7 wy7Var) {
        this.d = wy7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        wy7 wy7Var = this.d;
        e8f e8fVar = wy7Var.y0;
        int i = wy7Var.L;
        if (e8fVar != null) {
            return (CharSequence) e8fVar.a(Integer.valueOf(i));
        }
        return wy7Var.d(i);
    }
}
