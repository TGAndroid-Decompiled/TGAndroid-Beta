package defpackage;
public final class gq0 extends i3h {
    public final byte a;
    public final Object b;

    public gq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qe4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                iq0 iq0Var = (iq0) obj;
                ye2 ye2Var = iq0Var.j;
                if (ye2Var != null) {
                    iq0Var.j = null;
                    ye2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                qe4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((g58) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                qe4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                qe4.b("PasscodeView onAuthenticationFailed");
                ((g58) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(yk0 yk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qe4.b("BotBiometry onAuthenticationSucceeded");
                iq0 iq0Var = (iq0) obj;
                ye2 ye2Var = iq0Var.j;
                if (ye2Var != null) {
                    iq0Var.j = null;
                    ye2Var.a(Boolean.TRUE, yk0Var);
                    return;
                }
                return;
            default:
                qe4.b("PasscodeView onAuthenticationSucceeded");
                ((g58) obj).n(true);
                return;
        }
    }
}
