package defpackage;
public final class so0 extends mxd {
    public final byte a;
    public final Object b;

    public so0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ed4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                uo0 uo0Var = (uo0) obj;
                af2 af2Var = uo0Var.j;
                if (af2Var != null) {
                    uo0Var.j = null;
                    af2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                ed4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((k28) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                ed4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                ed4.b("PasscodeView onAuthenticationFailed");
                ((k28) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(gj0 gj0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ed4.b("BotBiometry onAuthenticationSucceeded");
                uo0 uo0Var = (uo0) obj;
                af2 af2Var = uo0Var.j;
                if (af2Var != null) {
                    uo0Var.j = null;
                    af2Var.a(Boolean.TRUE, gj0Var);
                    return;
                }
                return;
            default:
                ed4.b("PasscodeView onAuthenticationSucceeded");
                ((k28) obj).n(true);
                return;
        }
    }
}
