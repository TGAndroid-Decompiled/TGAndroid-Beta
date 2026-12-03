package defpackage;
public final class t96 implements Runnable {
    public final byte a;
    public final ba6 b;
    public final String c;

    public t96(ba6 ba6Var, String str, byte b) {
        this.a = b;
        this.b = ba6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ba6 ba6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    ba6Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ba6Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    ba6Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    ba6Var.x("fingerprintRow");
                    return;
                }
                return;
            case 1:
                ba6Var.w(str);
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    ba6Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ba6Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    ba6Var.x("emailRow");
                    return;
                }
                return;
            default:
                if (ba6Var.a()) {
                    ba6Var.w(str);
                    return;
                }
                return;
        }
    }
}
