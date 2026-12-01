package defpackage;
public final class dp0 extends vyd {
    public final byte a;
    public final Object b;

    public dp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ae4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                fp0 fp0Var = (fp0) obj;
                tf2 tf2Var = fp0Var.j;
                if (tf2Var != null) {
                    fp0Var.j = null;
                    tf2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                ae4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((o38) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                ae4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                ae4.b("PasscodeView onAuthenticationFailed");
                ((o38) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(rj0 rj0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ae4.b("BotBiometry onAuthenticationSucceeded");
                fp0 fp0Var = (fp0) obj;
                tf2 tf2Var = fp0Var.j;
                if (tf2Var != null) {
                    fp0Var.j = null;
                    tf2Var.a(Boolean.TRUE, rj0Var);
                    return;
                }
                return;
            default:
                ae4.b("PasscodeView onAuthenticationSucceeded");
                ((o38) obj).n(true);
                return;
        }
    }
}
