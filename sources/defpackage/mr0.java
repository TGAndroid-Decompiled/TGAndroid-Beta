package defpackage;
public final class mr0 extends v0g {
    public final byte a;
    public final Object b;

    public mr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i, CharSequence charSequence) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mk4.b("BotBiometry onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                or0 or0Var = (or0) obj;
                vi2 vi2Var = or0Var.j;
                if (vi2Var != null) {
                    or0Var.j = null;
                    vi2Var.a(Boolean.FALSE, null);
                    return;
                }
                return;
            default:
                mk4.b("PasscodeView onAuthenticationError " + i + " \"" + ((Object) charSequence) + "\"");
                ((vf8) obj).o(true);
                return;
        }
    }

    @Override
    public final void b() {
        switch (this.a) {
            case 0:
                mk4.b("BotBiometry onAuthenticationFailed");
                return;
            default:
                mk4.b("PasscodeView onAuthenticationFailed");
                ((vf8) this.b).o(true);
                return;
        }
    }

    @Override
    public final void c(yl0 yl0Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mk4.b("BotBiometry onAuthenticationSucceeded");
                or0 or0Var = (or0) obj;
                vi2 vi2Var = or0Var.j;
                if (vi2Var != null) {
                    or0Var.j = null;
                    vi2Var.a(Boolean.TRUE, yl0Var);
                    return;
                }
                return;
            default:
                mk4.b("PasscodeView onAuthenticationSucceeded");
                ((vf8) obj).n(true);
                return;
        }
    }
}
