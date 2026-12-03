package defpackage;
public final class v96 implements Runnable {
    public final byte a;
    public final da6 b;
    public final String c;

    public v96(da6 da6Var, String str, byte b) {
        this.a = b;
        this.b = da6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        da6 da6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    da6Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    da6Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    da6Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    da6Var.x("fingerprintRow");
                    return;
                }
                return;
            case 1:
                da6Var.w(str);
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    da6Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    da6Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    da6Var.x("emailRow");
                    return;
                }
                return;
            default:
                if (da6Var.a()) {
                    da6Var.w(str);
                    return;
                }
                return;
        }
    }
}
