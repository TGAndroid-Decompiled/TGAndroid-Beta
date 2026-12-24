package defpackage;
public final class cd6 implements Runnable {
    public final byte a;
    public final jd6 b;
    public final String c;

    public cd6(jd6 jd6Var, String str, byte b) {
        this.a = b;
        this.b = jd6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        jd6 jd6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    jd6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    jd6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    jd6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    jd6Var.y("fingerprintRow");
                    return;
                }
                return;
            case 1:
                if (jd6Var.a()) {
                    jd6Var.x(str);
                    return;
                }
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    jd6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    jd6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    jd6Var.y("emailRow");
                    return;
                }
                return;
            default:
                jd6Var.x(str);
                return;
        }
    }
}
