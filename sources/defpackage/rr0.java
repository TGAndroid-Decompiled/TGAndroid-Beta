package defpackage;
public final class rr0 extends mhe {
    public final byte a;
    public final Object b;

    public rr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tk4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                tr0 tr0Var = (tr0) obj;
                ej2 ej2Var = tr0Var.j;
                if (ej2Var != null) {
                    tr0Var.j = null;
                    ej2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                tk4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((ag8) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                tk4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                tk4.b("PasscodeView onAuthenticationFailed");
                ((ag8) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(bm0 bm0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tk4.b("BotBiometry onAuthenticationSucceeded");
                tr0 tr0Var = (tr0) obj;
                ej2 ej2Var = tr0Var.j;
                if (ej2Var != null) {
                    tr0Var.j = null;
                    ej2Var.a(Boolean.TRUE, bm0Var);
                    return;
                }
                return;
            default:
                tk4.b("PasscodeView onAuthenticationSucceeded");
                ((ag8) obj).n(true);
                return;
        }
    }
}
