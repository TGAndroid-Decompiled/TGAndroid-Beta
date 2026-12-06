package defpackage;
public final class ka6 implements Runnable {
    public final byte a;
    public final sa6 b;
    public final String c;

    public ka6(sa6 sa6Var, String str, byte b) {
        this.a = b;
        this.b = sa6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        sa6 sa6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    sa6Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    sa6Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    sa6Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    sa6Var.x("fingerprintRow");
                    return;
                }
                return;
            case 1:
                sa6Var.w(str);
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    sa6Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    sa6Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    sa6Var.x("emailRow");
                    return;
                }
                return;
            default:
                if (sa6Var.a()) {
                    sa6Var.w(str);
                    return;
                }
                return;
        }
    }
}
