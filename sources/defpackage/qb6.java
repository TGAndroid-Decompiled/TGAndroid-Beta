package defpackage;
public final class qb6 implements Runnable {
    public final byte a;
    public final xb6 b;
    public final String c;

    public qb6(xb6 xb6Var, String str, byte b) {
        this.a = b;
        this.b = xb6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        xb6 xb6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    xb6Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    xb6Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    xb6Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    xb6Var.x("fingerprintRow");
                    return;
                }
                return;
            case 1:
                xb6Var.w(str);
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    xb6Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    xb6Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    xb6Var.x("emailRow");
                    return;
                }
                return;
            default:
                if (xb6Var.a()) {
                    xb6Var.w(str);
                    return;
                }
                return;
        }
    }
}
