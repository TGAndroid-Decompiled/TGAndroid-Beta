package defpackage;
public final class o58 extends bga {
    public final t58 d;

    public o58(t58 t58Var) {
        this.d = t58Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        t58 t58Var = this.d;
        dxc dxcVar = t58Var.y0;
        int i = t58Var.L;
        if (dxcVar != null) {
            return (CharSequence) dxcVar.a(Integer.valueOf(i));
        }
        return t58Var.d(i);
    }
}
