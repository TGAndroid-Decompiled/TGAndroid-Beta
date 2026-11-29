package defpackage;
public final class sp0 extends fwd {
    public final byte a;
    public final Object b;

    public sp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fd4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                up0 up0Var = (up0) obj;
                wf2 wf2Var = up0Var.j;
                if (wf2Var != null) {
                    up0Var.j = null;
                    wf2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                fd4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((o18) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                fd4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                fd4.b("PasscodeView onAuthenticationFailed");
                ((o18) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(gk0 gk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fd4.b("BotBiometry onAuthenticationSucceeded");
                up0 up0Var = (up0) obj;
                wf2 wf2Var = up0Var.j;
                if (wf2Var != null) {
                    up0Var.j = null;
                    wf2Var.a(Boolean.TRUE, gk0Var);
                    return;
                }
                return;
            default:
                fd4.b("PasscodeView onAuthenticationSucceeded");
                ((o18) obj).n(true);
                return;
        }
    }
}
