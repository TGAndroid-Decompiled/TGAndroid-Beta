package defpackage;
public final class oc6 implements Runnable {
    public final byte a;
    public final vc6 b;
    public final String c;

    public oc6(vc6 vc6Var, String str, byte b) {
        this.a = b;
        this.b = vc6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        vc6 vc6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    vc6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    vc6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    vc6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    vc6Var.y("fingerprintRow");
                    return;
                }
                return;
            case 1:
                if (vc6Var.a()) {
                    vc6Var.x(str);
                    return;
                }
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    vc6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    vc6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    vc6Var.y("emailRow");
                    return;
                }
                return;
            default:
                vc6Var.x(str);
                return;
        }
    }
}
