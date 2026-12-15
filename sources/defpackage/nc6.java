package defpackage;
public final class nc6 implements Runnable {
    public final byte a;
    public final uc6 b;
    public final String c;

    public nc6(uc6 uc6Var, String str, byte b) {
        this.a = b;
        this.b = uc6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        uc6 uc6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    uc6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    uc6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    uc6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    uc6Var.y("fingerprintRow");
                    return;
                }
                return;
            case 1:
                if (uc6Var.a()) {
                    uc6Var.x(str);
                    return;
                }
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    uc6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    uc6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    uc6Var.y("emailRow");
                    return;
                }
                return;
            default:
                uc6Var.x(str);
                return;
        }
    }
}
