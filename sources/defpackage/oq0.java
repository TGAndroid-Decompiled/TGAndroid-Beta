package defpackage;
public final class oq0 extends nvg {
    public final byte a;
    public final Object b;

    public oq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ug4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                qq0 qq0Var = (qq0) obj;
                kg2 kg2Var = qq0Var.j;
                if (kg2Var != null) {
                    qq0Var.j = null;
                    kg2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                ug4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((r98) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                ug4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                ug4.b("PasscodeView onAuthenticationFailed");
                ((r98) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(el0 el0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ug4.b("BotBiometry onAuthenticationSucceeded");
                qq0 qq0Var = (qq0) obj;
                kg2 kg2Var = qq0Var.j;
                if (kg2Var != null) {
                    qq0Var.j = null;
                    kg2Var.a(Boolean.TRUE, el0Var);
                    return;
                }
                return;
            default:
                ug4.b("PasscodeView onAuthenticationSucceeded");
                ((r98) obj).n(true);
                return;
        }
    }
}
