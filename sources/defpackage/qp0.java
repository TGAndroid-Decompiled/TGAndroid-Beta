package defpackage;
public final class qp0 extends vzd {
    public final byte a;
    public final Object b;

    public qp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ve4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                sp0 sp0Var = (sp0) obj;
                hg2 hg2Var = sp0Var.j;
                if (hg2Var != null) {
                    sp0Var.j = null;
                    hg2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                ve4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((e48) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                ve4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                ve4.b("PasscodeView onAuthenticationFailed");
                ((e48) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(fk0 fk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ve4.b("BotBiometry onAuthenticationSucceeded");
                sp0 sp0Var = (sp0) obj;
                hg2 hg2Var = sp0Var.j;
                if (hg2Var != null) {
                    sp0Var.j = null;
                    hg2Var.a(Boolean.TRUE, fk0Var);
                    return;
                }
                return;
            default:
                ve4.b("PasscodeView onAuthenticationSucceeded");
                ((e48) obj).n(true);
                return;
        }
    }
}
