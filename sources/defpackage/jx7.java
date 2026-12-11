package defpackage;
public final class jx7 extends j6a {
    public final ox7 d;

    public jx7(ox7 ox7Var) {
        this.d = ox7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        ox7 ox7Var = this.d;
        ykc ykcVar = ox7Var.v0;
        int i = ox7Var.I;
        if (ykcVar != null) {
            return (CharSequence) ykcVar.a(Integer.valueOf(i));
        }
        return ox7Var.d(i);
    }
}
