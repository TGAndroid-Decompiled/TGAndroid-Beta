package defpackage;
public final class oq0 extends yrg {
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
                tg4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                qq0 qq0Var = (qq0) obj;
                jg2 jg2Var = qq0Var.j;
                if (jg2Var != null) {
                    qq0Var.j = null;
                    jg2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                tg4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((a88) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                tg4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                tg4.b("PasscodeView onAuthenticationFailed");
                ((a88) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(el0 el0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tg4.b("BotBiometry onAuthenticationSucceeded");
                qq0 qq0Var = (qq0) obj;
                jg2 jg2Var = qq0Var.j;
                if (jg2Var != null) {
                    qq0Var.j = null;
                    jg2Var.a(Boolean.TRUE, el0Var);
                    return;
                }
                return;
            default:
                tg4.b("PasscodeView onAuthenticationSucceeded");
                ((a88) obj).n(true);
                return;
        }
    }
}
