package defpackage;
public final class qc6 implements Runnable {
    public final byte a;
    public final xc6 b;
    public final String c;

    public qc6(xc6 xc6Var, String str, byte b) {
        this.a = b;
        this.b = xc6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        xc6 xc6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    xc6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    xc6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    xc6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    xc6Var.y("fingerprintRow");
                    return;
                }
                return;
            case 1:
                if (xc6Var.a()) {
                    xc6Var.x(str);
                    return;
                }
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    xc6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    xc6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    xc6Var.y("emailRow");
                    return;
                }
                return;
            default:
                xc6Var.x(str);
                return;
        }
    }
}
