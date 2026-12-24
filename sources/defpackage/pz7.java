package defpackage;
public final class pz7 extends o9a {
    public final uz7 d;

    public pz7(uz7 uz7Var) {
        this.d = uz7Var;
    }

    @Override
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override
    public final CharSequence d() {
        uz7 uz7Var = this.d;
        dqc dqcVar = uz7Var.v0;
        int i = uz7Var.I;
        if (dqcVar != null) {
            return (CharSequence) dqcVar.a(Integer.valueOf(i));
        }
        return uz7Var.d(i);
    }
}
