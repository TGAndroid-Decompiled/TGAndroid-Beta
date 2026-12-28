package defpackage;
public final class tc6 implements Runnable {
    public final byte a;
    public final zc6 b;
    public final String c;

    public tc6(zc6 zc6Var, String str, byte b) {
        this.a = b;
        this.b = zc6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        zc6 zc6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    zc6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    zc6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    zc6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    zc6Var.y("fingerprintRow");
                    return;
                }
                return;
            case 1:
                if ("disable".equalsIgnoreCase(str)) {
                    zc6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    zc6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    zc6Var.y("emailRow");
                    return;
                }
                return;
            case 2:
                zc6Var.x(str);
                return;
            default:
                if (zc6Var.a()) {
                    zc6Var.x(str);
                    return;
                }
                return;
        }
    }
}
