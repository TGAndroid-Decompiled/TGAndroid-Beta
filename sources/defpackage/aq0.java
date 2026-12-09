package defpackage;
public final class aq0 extends j2e {
    public final byte a;
    public final Object b;

    public aq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mf4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                cq0 cq0Var = (cq0) obj;
                pg2 pg2Var = cq0Var.j;
                if (pg2Var != null) {
                    cq0Var.j = null;
                    pg2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                mf4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((b78) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                mf4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                mf4.b("PasscodeView onAuthenticationFailed");
                ((b78) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(pk0 pk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mf4.b("BotBiometry onAuthenticationSucceeded");
                cq0 cq0Var = (cq0) obj;
                pg2 pg2Var = cq0Var.j;
                if (pg2Var != null) {
                    cq0Var.j = null;
                    pg2Var.a(Boolean.TRUE, pk0Var);
                    return;
                }
                return;
            default:
                mf4.b("PasscodeView onAuthenticationSucceeded");
                ((b78) obj).n(true);
                return;
        }
    }
}
