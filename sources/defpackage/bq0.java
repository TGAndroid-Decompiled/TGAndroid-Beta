package defpackage;
public final class bq0 extends e4e {
    public final byte a;
    public final Object b;

    public bq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bg4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                dq0 dq0Var = (dq0) obj;
                xg2 xg2Var = dq0Var.j;
                if (xg2Var != null) {
                    dq0Var.j = null;
                    xg2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                bg4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((t78) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                bg4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                bg4.b("PasscodeView onAuthenticationFailed");
                ((t78) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(qk0 qk0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bg4.b("BotBiometry onAuthenticationSucceeded");
                dq0 dq0Var = (dq0) obj;
                xg2 xg2Var = dq0Var.j;
                if (xg2Var != null) {
                    dq0Var.j = null;
                    xg2Var.a(Boolean.TRUE, qk0Var);
                    return;
                }
                return;
            default:
                bg4.b("PasscodeView onAuthenticationSucceeded");
                ((t78) obj).n(true);
                return;
        }
    }
}
