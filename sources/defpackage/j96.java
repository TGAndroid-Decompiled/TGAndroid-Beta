package defpackage;
public final class j96 implements Runnable {
    public final byte a;
    public final p96 b;
    public final String c;

    public j96(p96 p96Var, String str, byte b) {
        this.a = b;
        this.b = p96Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        p96 p96Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    p96Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    p96Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    p96Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    p96Var.y("fingerprintRow");
                    return;
                }
                return;
            case 1:
                if (p96Var.a()) {
                    p96Var.x(str);
                    return;
                }
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    p96Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    p96Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    p96Var.y("emailRow");
                    return;
                }
                return;
            default:
                p96Var.x(str);
                return;
        }
    }
}
