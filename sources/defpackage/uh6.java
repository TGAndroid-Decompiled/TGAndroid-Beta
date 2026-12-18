package defpackage;
public final class uh6 implements Runnable {
    public final byte a;
    public final bi6 b;
    public final String c;

    public uh6(bi6 bi6Var, String str, byte b) {
        this.a = b;
        this.b = bi6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        bi6 bi6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    bi6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    bi6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    bi6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    bi6Var.y("fingerprintRow");
                    return;
                }
                return;
            case 1:
                if (bi6Var.a()) {
                    bi6Var.x(str);
                    return;
                }
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    bi6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    bi6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    bi6Var.y("emailRow");
                    return;
                }
                return;
            default:
                bi6Var.x(str);
                return;
        }
    }
}
