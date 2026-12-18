package defpackage;
public final class rq0 extends wee {
    public final byte a;
    public final Object b;

    public rq0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pj4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                tq0 tq0Var = (tq0) obj;
                ai2 ai2Var = tq0Var.j;
                if (ai2Var != null) {
                    tq0Var.j = null;
                    ai2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                pj4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((me8) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                pj4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                pj4.b("PasscodeView onAuthenticationFailed");
                ((me8) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(bl0 bl0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pj4.b("BotBiometry onAuthenticationSucceeded");
                tq0 tq0Var = (tq0) obj;
                ai2 ai2Var = tq0Var.j;
                if (ai2Var != null) {
                    tq0Var.j = null;
                    ai2Var.a(Boolean.TRUE, bl0Var);
                    return;
                }
                return;
            default:
                pj4.b("PasscodeView onAuthenticationSucceeded");
                ((me8) obj).n(true);
                return;
        }
    }
}
