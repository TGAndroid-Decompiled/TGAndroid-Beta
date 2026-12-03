package defpackage;
public final class pp0 extends vzd {
    public final byte a;
    public final Object b;

    public pp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ue4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                rp0 rp0Var = (rp0) obj;
                gg2 gg2Var = rp0Var.j;
                if (gg2Var != null) {
                    rp0Var.j = null;
                    gg2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                ue4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((d48) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                ue4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                ue4.b("PasscodeView onAuthenticationFailed");
                ((d48) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(ek0 ek0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ue4.b("BotBiometry onAuthenticationSucceeded");
                rp0 rp0Var = (rp0) obj;
                gg2 gg2Var = rp0Var.j;
                if (gg2Var != null) {
                    rp0Var.j = null;
                    gg2Var.a(Boolean.TRUE, ek0Var);
                    return;
                }
                return;
            default:
                ue4.b("PasscodeView onAuthenticationSucceeded");
                ((d48) obj).n(true);
                return;
        }
    }
}
