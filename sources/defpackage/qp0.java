package defpackage;
public final class qp0 extends l1e {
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
                ef4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                sp0 sp0Var = (sp0) obj;
                gg2 gg2Var = sp0Var.j;
                if (gg2Var != null) {
                    sp0Var.j = null;
                    gg2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                ef4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((n58) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                ef4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                ef4.b("PasscodeView onAuthenticationFailed");
                ((n58) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(fk0 fk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ef4.b("BotBiometry onAuthenticationSucceeded");
                sp0 sp0Var = (sp0) obj;
                gg2 gg2Var = sp0Var.j;
                if (gg2Var != null) {
                    sp0Var.j = null;
                    gg2Var.a(Boolean.TRUE, fk0Var);
                    return;
                }
                return;
            default:
                ef4.b("PasscodeView onAuthenticationSucceeded");
                ((n58) obj).n(true);
                return;
        }
    }
}
