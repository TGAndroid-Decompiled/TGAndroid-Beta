package defpackage;
public final class qr0 extends gge {
    public final byte a;
    public final Object b;

    public qr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rk4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                sr0 sr0Var = (sr0) obj;
                cj2 cj2Var = sr0Var.j;
                if (cj2Var != null) {
                    sr0Var.j = null;
                    cj2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                rk4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((af8) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                rk4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                rk4.b("PasscodeView onAuthenticationFailed");
                ((af8) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(bm0 bm0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rk4.b("BotBiometry onAuthenticationSucceeded");
                sr0 sr0Var = (sr0) obj;
                cj2 cj2Var = sr0Var.j;
                if (cj2Var != null) {
                    sr0Var.j = null;
                    cj2Var.a(Boolean.TRUE, bm0Var);
                    return;
                }
                return;
            default:
                rk4.b("PasscodeView onAuthenticationSucceeded");
                ((af8) obj).n(true);
                return;
        }
    }
}
