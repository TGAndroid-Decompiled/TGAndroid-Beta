package defpackage;
public final class vp0 extends q1e {
    public final byte a;
    public final Object b;

    public vp0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                xp0 xp0Var = (xp0) obj;
                lg2 lg2Var = xp0Var.j;
                if (lg2Var != null) {
                    xp0Var.j = null;
                    lg2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                if4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((v58) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                if4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                if4.b("PasscodeView onAuthenticationFailed");
                ((v58) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(kk0 kk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if4.b("BotBiometry onAuthenticationSucceeded");
                xp0 xp0Var = (xp0) obj;
                lg2 lg2Var = xp0Var.j;
                if (lg2Var != null) {
                    xp0Var.j = null;
                    lg2Var.a(Boolean.TRUE, kk0Var);
                    return;
                }
                return;
            default:
                if4.b("PasscodeView onAuthenticationSucceeded");
                ((v58) obj).n(true);
                return;
        }
    }
}
