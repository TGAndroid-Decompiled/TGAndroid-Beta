package defpackage;
public final class gy7 extends n7a {
    public final ly7 d;

    public gy7(ly7 ly7Var) {
        this.d = ly7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        ly7 ly7Var = this.d;
        rmc rmcVar = ly7Var.v0;
        int i = ly7Var.I;
        if (rmcVar != null) {
            return (CharSequence) rmcVar.a(Integer.valueOf(i));
        }
        return ly7Var.d(i);
    }
}
