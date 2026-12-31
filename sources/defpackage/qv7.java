package defpackage;
public final class qv7 extends t2a {
    public final vv7 d;

    public qv7(vv7 vv7Var) {
        this.d = vv7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        vv7 vv7Var = this.d;
        zjf zjfVar = vv7Var.y0;
        int i = vv7Var.L;
        if (zjfVar != null) {
            return (CharSequence) zjfVar.a(Integer.valueOf(i));
        }
        return vv7Var.d(i);
    }
}
