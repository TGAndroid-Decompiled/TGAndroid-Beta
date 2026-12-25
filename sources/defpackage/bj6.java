package defpackage;
public final class bj6 implements Runnable {
    public final byte a;
    public final ij6 b;
    public final String c;

    public bj6(ij6 ij6Var, String str, byte b) {
        this.a = b;
        this.b = ij6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ij6 ij6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    ij6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ij6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    ij6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    ij6Var.y("fingerprintRow");
                    return;
                }
                return;
            case 1:
                if (ij6Var.a()) {
                    ij6Var.x(str);
                    return;
                }
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    ij6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ij6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    ij6Var.y("emailRow");
                    return;
                }
                return;
            default:
                ij6Var.x(str);
                return;
        }
    }
}
